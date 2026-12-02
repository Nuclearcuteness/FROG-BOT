package p358p;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p020C2.C0445e;
import p028D1.C0539k;
import p045F1.C1051b;
import p045F1.C1054e;
import p045F1.C1057h;
import p045F1.C1058i;
import p294i.AbstractC7721a;
import p307j1.AbstractC8894f;
import p316k1.AbstractC8970b;
import p335m2.C10127h;
import p343n1.C10269d;
import p343n1.InterfaceC10268c;
import p403u3.C11272S;

/* renamed from: p.B */
/* loaded from: classes3.dex */
public class C10381B {

    /* renamed from: d */
    public static final int[] f44280d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a */
    public final /* synthetic */ int f44281a = 2;

    /* renamed from: b */
    public View f44282b;

    /* renamed from: c */
    public Object f44283c;

    public /* synthetic */ C10381B() {
    }

    /* renamed from: a */
    public KeyListener m16642a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C11272S) ((C0445e) this.f44283c).f1553n).getClass();
        if (keyListener instanceof C1054e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C1054e(keyListener);
    }

    /* renamed from: b */
    public void mo16643b(AttributeSet attributeSet, int i8) {
        switch (this.f44281a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f44282b;
                C10127h m16219C = C10127h.m16219C(absSeekBar.getContext(), attributeSet, f44280d, i8);
                Drawable m16245x = m16219C.m16245x(0);
                if (m16245x != null) {
                    if (m16245x instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) m16245x;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i9 = 0; i9 < numberOfFrames; i9++) {
                            Drawable m16646e = m16646e(animationDrawable.getFrame(i9), true);
                            m16646e.setLevel(10000);
                            animationDrawable2.addFrame(m16646e, animationDrawable.getDuration(i9));
                        }
                        animationDrawable2.setLevel(10000);
                        m16245x = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(m16245x);
                }
                Drawable m16245x2 = m16219C.m16245x(1);
                if (m16245x2 != null) {
                    absSeekBar.setProgressDrawable(m16646e(m16245x2, false));
                }
                m16219C.m16223D();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.f44282b).getContext().obtainStyledAttributes(attributeSet, AbstractC7721a.f31575i, i8, 0);
                try {
                    boolean z8 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    m16645d(z8);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    /* renamed from: c */
    public C1051b m16644c(InputConnection inputConnection, EditorInfo editorInfo) {
        C0445e c0445e = (C0445e) this.f44283c;
        if (inputConnection == null) {
            c0445e.getClass();
            inputConnection = null;
        } else {
            C11272S c11272s = (C11272S) c0445e.f1553n;
            c11272s.getClass();
            if (!(inputConnection instanceof C1051b)) {
                inputConnection = new C1051b((EditText) c11272s.f47926n, inputConnection, editorInfo);
            }
        }
        return (C1051b) inputConnection;
    }

    /* renamed from: d */
    public void m16645d(boolean z8) {
        C1058i c1058i = (C1058i) ((C11272S) ((C0445e) this.f44283c).f1553n).f47927o;
        if (c1058i.f3737o != z8) {
            if (c1058i.f3736n != null) {
                C0539k m1335a = C0539k.m1335a();
                C1057h c1057h = c1058i.f3736n;
                m1335a.getClass();
                AbstractC8970b.m15024i(c1057h, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = m1335a.f1895a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    m1335a.f1896b.remove(c1057h);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            c1058i.f3737o = z8;
            if (z8) {
                C1058i.m2140a(c1058i.f3735m, C0539k.m1335a().m1337b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public Drawable m16646e(Drawable drawable, boolean z8) {
        if (drawable instanceof InterfaceC10268c) {
            C10269d c10269d = (C10269d) ((InterfaceC10268c) drawable);
            Drawable drawable2 = c10269d.f43747r;
            if (drawable2 != null) {
                c10269d.m16381d(m16646e(drawable2, z8));
                return drawable;
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i8 = 0; i8 < numberOfLayers; i8++) {
                    int id = layerDrawable.getId(i8);
                    drawableArr[i8] = m16646e(layerDrawable.getDrawable(i8), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i9 = 0; i9 < numberOfLayers; i9++) {
                    layerDrawable2.setId(i9, layerDrawable.getId(i9));
                    if (Build.VERSION.SDK_INT >= 23) {
                        AbstractC8894f.m14785u(layerDrawable, layerDrawable2, i9);
                    }
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f44283c) == null) {
                    this.f44283c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z8 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public C10381B(AbsSeekBar absSeekBar) {
        this.f44282b = absSeekBar;
    }

    public C10381B(EditText editText) {
        this.f44282b = editText;
        this.f44283c = new C0445e(editText);
    }
}
