package com.example.devorbit;

import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class videoplayer extends AppCompatActivity {
    ImageView fullscreen_icon;
    boolean isFullscreen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_videoplayer);

        // Initialize fullscreen icon and set click listener
        fullscreen_icon = findViewById(R.id.fullscreen_icon);
        fullscreen_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                toggleFullscreen();
            }
        });

        // Get the video URL from the intent
        String videoUrl = getIntent().getStringExtra("Videourl");
        if (videoUrl != null && !videoUrl.isEmpty()) {
            VideoView videoView = findViewById(R.id.videoscreen);
            videoView.setVideoURI(Uri.parse(videoUrl));

            // Set up MediaController
            videoView.setOnPreparedListener(mp -> {
                MediaController mediaController = new MediaController(videoplayer.this);
                mediaController.setAnchorView(videoView);
                videoView.setMediaController(mediaController);
                mp.start();
            });

            // Handle video buffering info
            videoView.setOnInfoListener((mp, what, extra) -> {
                if (what == MediaPlayer.MEDIA_INFO_BUFFERING_START) {
                    // Show buffering UI or handle buffering state
                } else if (what == MediaPlayer.MEDIA_INFO_BUFFERING_END) {
                    // Hide buffering UI or handle buffering end state
                }
                return true;
            });

            // Handle error scenario
            videoView.setOnErrorListener((mp, what, extra) -> {
                // Show error message in toast
                Toast.makeText(videoplayer.this, "Error loading video", Toast.LENGTH_SHORT).show();
                return true;
            });

        } else {
            Toast.makeText(this, "Video URL is missing or invalid.", Toast.LENGTH_SHORT).show();
            finish(); // Close the activity
        }
    }

    // Handle fullscreen toggle
    private void toggleFullscreen() {
        if (isFullscreen) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        } else {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        }
        isFullscreen = !isFullscreen;
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            // Hide system UI for immersive experience
            View decorView = getWindow().getDecorView();
            decorView.setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
                            View.SYSTEM_UI_FLAG_LAYOUT_STABLE |
                            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                            View.SYSTEM_UI_FLAG_FULLSCREEN |
                            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            );
        }
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);

        // When the configuration changes (orientation change), update the position of fullscreen_icon
        if (newConfig.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            // In landscape mode, position fullscreen icon to the top-right
            fullscreen_icon.setVisibility(View.VISIBLE);
        } else if (newConfig.orientation == Configuration.ORIENTATION_PORTRAIT) {
            // In portrait mode, position fullscreen icon to the top-right
            fullscreen_icon.setVisibility(View.VISIBLE);
        }
    }
}
