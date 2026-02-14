// ============================================
// MainActivity.java
// ============================================
package com.darborjowan.app;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.ui.StyledPlayerView;

public class MainActivity extends AppCompatActivity {
    
    private ExoPlayer player;
    private StyledPlayerView playerView;
    private ScrollView scrollView;
    private Button btnDiscover;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Initialiser les vues
        initViews();
        
        // Initialiser le lecteur vidéo
        initVideoPlayer();
        
        // Configurer le bouton
        setupButton();
    }
    
    private void initViews() {
        playerView = findViewById(R.id.playerView);
        scrollView = findViewById(R.id.scrollView);
        btnDiscover = findViewById(R.id.btnDiscover);
    }
    
    private void initVideoPlayer() {
        // Créer le lecteur ExoPlayer
        player = new ExoPlayer.Builder(this).build();
        
        // Attacher le lecteur à la vue
        playerView.setPlayer(player);
        
        // Cacher les contrôles
        playerView.setUseController(false);
        
        // URL de la vidéo
        String videoUrl = "https://res.cloudinary.com/da7tgj7kw/video/upload/v1770978763/background.mp4_hg3a8z.mp4";
        
        // Créer l'item média
        MediaItem mediaItem = MediaItem.fromUri(Uri.parse(videoUrl));
        
        // Configurer le lecteur
        player.setMediaItem(mediaItem);
        player.setRepeatMode(Player.REPEAT_MODE_ALL);
        player.setVolume(0f); // Muet
        player.prepare();
        player.setPlayWhenReady(true);
    }
    
    private void setupButton() {
        btnDiscover.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Scroll vers la section services
                scrollToServices();
            }
        });
    }
    
    private void scrollToServices() {
        // Calculer la position de la section services
        View servicesSection = findViewById(R.id.servicesSection);
        if (servicesSection != null) {
            scrollView.smoothScrollTo(0, servicesSection.getTop());
        }
    }
    
    @Override
    protected void onStart() {
        super.onStart();
        if (player != null) {
            player.play();
        }
    }
    
    @Override
    protected void onStop() {
        super.onStop();
        if (player != null) {
            player.pause();
        }
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player != null) {
            player.release();
            player = null;
        }
    }
}


// ============================================
// activity_main.xml
// Placez ce fichier dans res/layout/
// ============================================
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/scrollView"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#0A0A0A"
    android:fillViewport="true">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical">

        <!-- SECTION HERO -->
        <FrameLayout
            android:layout_width="match_parent"
            android:layout_height="700dp">

            <!-- Vidéo de fond -->
            <com.google.android.exoplayer2.ui.StyledPlayerView
                android:id="@+id/playerView"
                android:layout_width="match_parent"
                android:layout_height="match_parent" />

            <!-- Overlay sombre -->
            <View
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:background="@drawable/gradient_overlay" />

            <!-- Overlay supplémentaire -->
            <View
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:background="#99000000" />

            <!-- Contenu principal -->
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:orientation="vertical"
                android:gravity="center"
                android:padding="24dp">

                <!-- Titre principal -->
                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="DAR BORJOWAN"
                    android:textSize="48sp"
                    android:textColor="#D4AF37"
                    android:fontFamily="sans-serif-light"
                    android:letterSpacing="0.2"
                    android:textAlignment="center"
                    android:layout_marginBottom="8dp" />

                <!-- Ligne décorative -->
                <View
                    android:layout_width="80dp"
                    android:layout_height="1dp"
                    android:background="#99D4AF37"
                    android:layout_marginBottom="24dp" />

                <!-- Sous-titre -->
                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="Styliste des mariées marocaines"
                    android:textSize="24sp"
                    android:textColor="#E6FFFFFF"
                    android:fontFamily="sans-serif-light"
                    android:textStyle="italic"
                    android:textAlignment="center"
                    android:layout_marginBottom="16dp" />

                <!-- Description -->
                <TextView
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:text="Sublimez votre jour unique avec nos créations sur mesure, alliant l'excellence de la tradition marocaine et l'audace de la modernité."
                    android:textSize="16sp"
                    android:textColor="#D1D5DB"
                    android:fontFamily="sans-serif-light"
                    android:textAlignment="center"
                    android:lineSpacingExtra="8dp"
                    android:paddingStart="16dp"
                    android:paddingEnd="16dp"
                    android:layout_marginBottom="32dp" />

                <!-- Bouton CTA -->
                <Button
                    android:id="@+id/btnDiscover"
                    android:layout_width="wrap_content"
                    android:layout_height="56dp"
                    android:minWidth="250dp"
                    android:text="Découvrir nos services"
                    android:textSize="16sp"
                    android:textColor="#FFFFFF"
                    android:background="@drawable/button_background"
                    android:elevation="8dp"
                    android:layout_marginTop="16dp" />

            </LinearLayout>

            <!-- Indicateur de scroll -->
            <LinearLayout
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_gravity="bottom|center_horizontal"
                android:orientation="vertical"
                android:gravity="center"
                android:layout_marginBottom="40dp">

                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="EXPLORER"
                    android:textSize="10sp"
                    android:textColor="#B3FFFFFF"
                    android:letterSpacing="0.3"
                    android:fontFamily="sans-serif-light" />

                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="↓"
                    android:textSize="24sp"
                    android:textColor="#B3FFFFFF"
                    android:layout_marginTop="8dp" />
            </LinearLayout>

        </FrameLayout>

        <!-- SECTION SERVICES -->
        <LinearLayout
            android:id="@+id/servicesSection"
            android:layout_width="match_parent"
            android:layout_height="400dp"
            android:orientation="vertical"
            android:gravity="center"
            android:background="#0A0A0A">

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="NOS SERVICES"
                android:textSize="32sp"
                android:textColor="#D4AF37"
                android:fontFamily="sans-serif-light"
                android:letterSpacing="0.2" />

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Section en cours de création..."
                android:textSize="16sp"
                android:textColor="#9CA3AF"
                android:layout_marginTop="16dp" />

        </LinearLayout>

    </LinearLayout>
</ScrollView>


// ============================================
// gradient_overlay.xml
// Placez ce fichier dans res/drawable/
// ============================================
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <gradient
        android:type="linear"
        android:angle="90"
        android:startColor="#99000000"
        android:centerColor="#33000000"
        android:endColor="#CC000000" />
</shape>


// ============================================
// button_background.xml
// Placez ce fichier dans res/drawable/
// ============================================
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <solid android:color="#CC880E4F" />
    <corners android:radius="50dp" />
</shape>


// ============================================
// build.gradle (Module: app)
// Ajoutez ces dépendances
// ============================================
dependencies {
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.11.0'
    
    // ExoPlayer pour la vidéo
    implementation 'com.google.android.exoplayer:exoplayer:2.19.1'
    implementation 'com.google.android.exoplayer:exoplayer-core:2.19.1'
    implementation 'com.google.android.exoplayer:exoplayer-ui:2.19.1'
}


// ============================================
// AndroidManifest.xml
// Ajoutez cette permission
// ============================================
<uses-permission android:name="android.permission.INTERNET" />
