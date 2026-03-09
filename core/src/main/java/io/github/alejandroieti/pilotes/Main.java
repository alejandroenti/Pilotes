package io.github.alejandroieti.pilotes;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {

    private float ballSize;

    private SpriteBatch batch;
    private FitViewport viewport;

    private Texture ballTexture;
    private float posx, posy, velx, vely;
    private float w, h;

    @Override
    public void create() {
        batch = new SpriteBatch();
        viewport = new FitViewport(8, 5);

        ballSize = 1f;

        Pixmap ballPixmap = new Pixmap(100,100,Pixmap.Format.RGBA8888);
        ballPixmap.setColor(Color.RED);
        ballPixmap.fillCircle(50,50,50);
        ballTexture = new Texture(ballPixmap);

        posx = posy = 0f;
        velx = vely = 1f;

        w = viewport.getWorldWidth();
        h = viewport.getWorldHeight();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        float delta = Gdx.graphics.getDeltaTime();

        w = viewport.getWorldWidth();
        h = viewport.getWorldHeight();

        // Calcluar els rebots
        if (posx <= 0f || posx + ballSize >= w) velx *= -1;
        if (posy <= 0f || posy + ballSize >= h) vely *= -1;

        posx = posx + velx * delta;
        posy = posy + vely * delta;

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();

        batch.draw(ballTexture,posx,posy,ballSize,ballSize);

        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}
