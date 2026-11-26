package com.mano.learnabc;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;

import com.mano.learnabc.R;

public class LearningModule extends AppCompatActivity implements View.OnClickListener {
    Intent intent;
    ImageView img;
    int image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learning);

        ImageButton a = findViewById(R.id.letter_a);
        a.setOnClickListener(this);
        ImageButton b = findViewById(R.id.letter_b);
        b.setOnClickListener(this);
        ImageButton c = findViewById(R.id.letter_c);
        c.setOnClickListener(this);
        ImageButton d = findViewById(R.id.letter_d);
        d.setOnClickListener(this);
        ImageButton e = findViewById(R.id.letter_e);
        e.setOnClickListener(this);
        ImageButton f = findViewById(R.id.letter_f);
        f.setOnClickListener(this);
        ImageButton g = findViewById(R.id.letter_g);
        g.setOnClickListener(this);
        ImageButton h = findViewById(R.id.letter_h);
        h.setOnClickListener(this);
        ImageButton i = findViewById(R.id.letter_i);
        i.setOnClickListener(this);
        ImageButton j = findViewById(R.id.letter_j);
        j.setOnClickListener(this);
        ImageButton k = findViewById(R.id.letter_k);
        k.setOnClickListener(this);
        ImageButton l = findViewById(R.id.letter_l);
        l.setOnClickListener(this);
        ImageButton m = findViewById(R.id.letter_m);
        m.setOnClickListener(this);
        ImageButton n = findViewById(R.id.letter_n);
        n.setOnClickListener(this);
        ImageButton o = findViewById(R.id.letter_o);
        o.setOnClickListener(this);
        ImageButton p = findViewById(R.id.letter_p);
        p.setOnClickListener(this);
        ImageButton q = findViewById(R.id.letter_q);
        q.setOnClickListener(this);
        ImageButton r = findViewById(R.id.letter_r);
        r.setOnClickListener(this);
        ImageButton s = findViewById(R.id.letter_s);
        s.setOnClickListener(this);
        ImageButton t = findViewById(R.id.letter_t);
        t.setOnClickListener(this);
        ImageButton u = findViewById(R.id.letter_u);
        u.setOnClickListener(this);
        ImageButton v = findViewById(R.id.letter_v);
        v.setOnClickListener(this);
        ImageButton w = findViewById(R.id.letter_w);
        w.setOnClickListener(this);
        ImageButton x = findViewById(R.id.letter_x);
        x.setOnClickListener(this);
        ImageButton y = findViewById(R.id.letter_y);
        y.setOnClickListener(this);
        ImageButton z = findViewById(R.id.letter_z);
        z.setOnClickListener(this);

        intent = new Intent(LearningModule.this, Words.class);
    }


    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.letter_a) {
            image = R.drawable.word_a;
        } else if (view.getId() == R.id.letter_b) {
            image = R.drawable.word_b;
        } else if (view.getId() == R.id.letter_c) {
            image = R.drawable.word_c;
        } else if (view.getId() == R.id.letter_d) {
            image = R.drawable.word_d;
        } else if (view.getId() == R.id.letter_e) {
            image = R.drawable.word_e;
        } else if (view.getId() == R.id.letter_f) {
            image = R.drawable.word_f;
        } else if (view.getId() == R.id.letter_g) {
            image = R.drawable.word_g;
        } else if (view.getId() == R.id.letter_h) {
            image = R.drawable.word_h;
        } else if (view.getId() == R.id.letter_i) {
            image = R.drawable.word_i;
        } else if (view.getId() == R.id.letter_j) {
            image = R.drawable.word_j;
        } else if (view.getId() == R.id.letter_k) {
            image = R.drawable.word_k;
        } else if (view.getId() == R.id.letter_l) {
            image = R.drawable.word_l;
        } else if (view.getId() == R.id.letter_m) {
            image = R.drawable.word_m;
        } else if (view.getId() == R.id.letter_n) {
            image = R.drawable.word_n;
        } else if (view.getId() == R.id.letter_o) {
            image = R.drawable.word_o;
        } else if (view.getId() == R.id.letter_p) {
            image = R.drawable.word_p;
        } else if (view.getId() == R.id.letter_q) {
            image = R.drawable.word_q;
        } else if (view.getId() == R.id.letter_r) {
            image = R.drawable.word_r;
        } else if (view.getId() == R.id.letter_s) {
            image = R.drawable.word_s;
        } else if (view.getId() == R.id.letter_t) {
            image = R.drawable.word_t;
        } else if (view.getId() == R.id.letter_u) {
            image = R.drawable.word_u;
        } else if (view.getId() == R.id.letter_v) {
            image = R.drawable.word_v;
        } else if (view.getId() == R.id.letter_w) {
            image = R.drawable.word_w;
        } else if (view.getId() == R.id.letter_x) {
            image = R.drawable.word_x;
        } else if (view.getId() == R.id.letter_y) {
            image = R.drawable.word_y;
        } else if (view.getId() == R.id.letter_z) {
            image = R.drawable.word_z;
        }

        if (image != 0) {
            intent.putExtra("wordImage", image);
            startActivity(intent);
        }
    }
}