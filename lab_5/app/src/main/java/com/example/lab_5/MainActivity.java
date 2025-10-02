package com.example.lab_5;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.*;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Các button XML
    private Button btnFadeInXml, btnFadeOutXml, btnBlinkXml, btnZoomInXml,
            btnZoomOutXml, btnRotateXml, btnMoveXml, btnSlideUpXml,
            btnBounceXml, btnCombineXml;

    // Các button CODE
    private Button btnFadeInCode, btnFadeOutCode, btnBlinkCode, btnZoomInCode,
            btnZoomOutCode, btnRotateCode, btnMoveCode, btnSlideUpCode,
            btnBounceCode, btnCombineCode;

    private ImageView ivUitLogo;
    private Animation.AnimationListener animationListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewsByIds();
        initVariables();

        // ===== Bài tập 1: Gắn sự kiện click cho các button XML =====
        handleClickAnimationXml(btnFadeInXml, R.anim.anim_fade_in);
        handleClickAnimationXml(btnFadeOutXml, R.anim.anim_fade_out);
        handleClickAnimationXml(btnBlinkXml, R.anim.anim_blink);
        handleClickAnimationXml(btnZoomInXml, R.anim.anim_zoom_in);
        handleClickAnimationXml(btnZoomOutXml, R.anim.anim_zoom_out);
        handleClickAnimationXml(btnRotateXml, R.anim.anim_rotate);
        handleClickAnimationXml(btnMoveXml, R.anim.anim_move);
        handleClickAnimationXml(btnSlideUpXml, R.anim.anim_slide_up);
        handleClickAnimationXml(btnBounceXml, R.anim.anim_bounce);
        handleClickAnimationXml(btnCombineXml, R.anim.anim_combine);

        // ===== Bài tập 2: Gắn sự kiện click cho các button CODE =====
        handleClickAnimationCode(btnFadeInCode, createFadeIn());
        handleClickAnimationCode(btnFadeOutCode, createFadeOut());
        handleClickAnimationCode(btnBlinkCode, createBlink());
        handleClickAnimationCode(btnZoomInCode, createZoomIn());
        handleClickAnimationCode(btnZoomOutCode, createZoomOut());
        handleClickAnimationCode(btnRotateCode, createRotate());
        handleClickAnimationCode(btnMoveCode, createMove());
        handleClickAnimationCode(btnSlideUpCode, createSlideUp());
        handleClickAnimationCode(btnBounceCode, createBounce());
        handleClickAnimationCode(btnCombineCode, createCombine());

        // ===== Bài tập 3: Click logo mở Activity mới với animation =====
        ivUitLogo.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);

            // Hiệu ứng chuyển Activity
            // Cách 1: Fade in / Fade out
            // overridePendingTransition(R.anim.anim_fade_in, R.anim.anim_fade_out);

            // Cách 2: Slide từ phải qua trái
            overridePendingTransition(R.anim.slide_out_right, R.anim.slide_in_left);
        });
    }

    // Tìm view theo ID
    private void findViewsByIds() {
        ivUitLogo = findViewById(R.id.iv_uit_logo);

        // XML
        btnFadeInXml = findViewById(R.id.btn_fade_in_xml);
        btnFadeOutXml = findViewById(R.id.btn_fade_out_xml);
        btnBlinkXml = findViewById(R.id.btn_blink_xml);
        btnZoomInXml = findViewById(R.id.btn_zoom_in_xml);
        btnZoomOutXml = findViewById(R.id.btn_zoom_out_xml);
        btnRotateXml = findViewById(R.id.btn_rotate_xml);
        btnMoveXml = findViewById(R.id.btn_move_xml);
        btnSlideUpXml = findViewById(R.id.btn_slide_up_xml);
        btnBounceXml = findViewById(R.id.btn_bounce_xml);
        btnCombineXml = findViewById(R.id.btn_combine_xml);

        // CODE
        btnFadeInCode = findViewById(R.id.btn_fade_in_code);
        btnFadeOutCode = findViewById(R.id.btn_fade_out_code);
        btnBlinkCode = findViewById(R.id.btn_blink_code);
        btnZoomInCode = findViewById(R.id.btn_zoom_in_code);
        btnZoomOutCode = findViewById(R.id.btn_zoom_out_code);
        btnRotateCode = findViewById(R.id.btn_rotate_code);
        btnMoveCode = findViewById(R.id.btn_move_code);
        btnSlideUpCode = findViewById(R.id.btn_slide_up_code);
        btnBounceCode = findViewById(R.id.btn_bounce_code);
        btnCombineCode = findViewById(R.id.btn_combine_code);
    }

    // Listener cho animation
    private void initVariables() {
        animationListener = new Animation.AnimationListener() {
            @Override public void onAnimationStart(Animation animation) {}
            @Override public void onAnimationEnd(Animation animation) {
                Toast.makeText(getApplicationContext(), "Animation Stopped", Toast.LENGTH_SHORT).show();
            }
            @Override public void onAnimationRepeat(Animation animation) {}
        };
    }

    // Hàm xử lý animation từ XML
    private void handleClickAnimationXml(Button btn, int animId) {
        btn.setOnClickListener(v -> {
            Animation anim = AnimationUtils.loadAnimation(getApplicationContext(), animId);
            anim.setAnimationListener(animationListener);
            ivUitLogo.startAnimation(anim);
        });
    }

    // Hàm xử lý animation từ CODE
    private void handleClickAnimationCode(Button btn, final Animation animation) {
        btn.setOnClickListener(v -> {
            animation.setAnimationListener(animationListener);
            ivUitLogo.startAnimation(animation);
        });
    }

    // ===== Các animation CODE (Bài 2) =====
    private Animation createFadeIn() {
        AlphaAnimation anim = new AlphaAnimation(0.0f, 1.0f);
        anim.setDuration(1000);
        return anim;
    }

    private Animation createFadeOut() {
        AlphaAnimation anim = new AlphaAnimation(1.0f, 0.0f);
        anim.setDuration(1000);
        return anim;
    }

    private Animation createBlink() {
        AlphaAnimation anim = new AlphaAnimation(0.0f, 1.0f);
        anim.setDuration(300);
        anim.setRepeatMode(Animation.REVERSE);
        anim.setRepeatCount(3);
        return anim;
    }

    private Animation createZoomIn() {
        ScaleAnimation anim = new ScaleAnimation(
                1f, 3f, 1f, 3f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        anim.setDuration(1000);
        return anim;
    }

    private Animation createZoomOut() {
        ScaleAnimation anim = new ScaleAnimation(
                1f, 0.5f, 1f, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        anim.setDuration(1000);
        return anim;
    }

    private Animation createRotate() {
        RotateAnimation anim = new RotateAnimation(
                0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        anim.setDuration(600);
        anim.setRepeatCount(2);
        return anim;
    }

    private Animation createMove() {
        TranslateAnimation anim = new TranslateAnimation(
                Animation.RELATIVE_TO_PARENT, 0f,
                Animation.RELATIVE_TO_PARENT, 0.75f,
                Animation.RELATIVE_TO_PARENT, 0f,
                Animation.RELATIVE_TO_PARENT, 0f);
        anim.setDuration(800);
        return anim;
    }

    private Animation createSlideUp() {
        ScaleAnimation anim = new ScaleAnimation(
                1f, 1f, 1f, 0f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 1f);
        anim.setDuration(500);
        return anim;
    }

    private Animation createBounce() {
        ScaleAnimation anim = new ScaleAnimation(
                1f, 1f, 0f, 1f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 1f);
        anim.setDuration(500);
        return anim;
    }

    private Animation createCombine() {
        AnimationSet set = new AnimationSet(true);

        ScaleAnimation zoom = new ScaleAnimation(
                1f, 3f, 1f, 3f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        zoom.setDuration(2000);

        RotateAnimation rotate = new RotateAnimation(
                0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        rotate.setDuration(1000);
        rotate.setRepeatCount(2);

        set.addAnimation(zoom);
        set.addAnimation(rotate);

        return set;
    }
}
