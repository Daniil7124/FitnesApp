package com.example.fitnessapp.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.fitnessapp.R;

public class VideoPlayerActivity extends AppCompatActivity {
    public static final String EXTRA_VIDEO_URI = "VIDEO_URI";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        TextView tvTitle = findViewById(R.id.tvVideoTitle);
        VideoView videoView = findViewById(R.id.videoView);

        String videoUri = getIntent().getStringExtra(EXTRA_VIDEO_URI);
        if (videoUri == null || videoUri.isEmpty()) {
            Toast.makeText(this, "Видео не найдено", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvTitle.setText("Просмотр видео");
        Uri uri = Uri.parse(videoUri);

        videoView.setVideoURI(uri);
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);
        videoView.requestFocus();
        videoView.setOnPreparedListener(mp -> videoView.start());
        videoView.setOnErrorListener((mp, what, extra) -> {
            Log.e("VideoPlayerActivity", "Video playback error what=" + what + " extra=" + extra + " uri=" + uri);
            Toast.makeText(this, "Не удалось воспроизвести видео, пробую открыть внешним приложением", Toast.LENGTH_LONG).show();
            Intent fallback = new Intent(Intent.ACTION_VIEW);
            fallback.setDataAndType(uri, "video/*");
            fallback.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            try {
                startActivity(fallback);
            } catch (Exception e) {
                Toast.makeText(this, "Внешнее приложение для видео не найдено", Toast.LENGTH_SHORT).show();
            }
            return true;
        });
    }
}
