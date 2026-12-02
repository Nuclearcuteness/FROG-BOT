package p419w3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.SurfaceSyncGroup;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.p232ui.AspectRatioFrameLayout;
import androidx.media3.p232ui.SubtitleView;
import com.frogmode.skeleton.R;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p129P.AbstractC3489c;
import p172U1.C4657H0;
import p172U1.C4674Z;
import p172U1.C4720w0;
import p172U1.C4722x0;
import p172U1.InterfaceC4684e0;
import p172U1.InterfaceC4705p;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8318Q;
import p396t3.RunnableC11039R0;

/* renamed from: w3.D */
/* loaded from: classes3.dex */
public final class C11729D extends FrameLayout {

    /* renamed from: A */
    public final Handler f49598A;

    /* renamed from: B */
    public final Class f49599B;

    /* renamed from: C */
    public final Method f49600C;

    /* renamed from: D */
    public final Object f49601D;

    /* renamed from: E */
    public InterfaceC4684e0 f49602E;

    /* renamed from: F */
    public boolean f49603F;

    /* renamed from: G */
    public InterfaceC11726A f49604G;

    /* renamed from: H */
    public InterfaceC11759r f49605H;

    /* renamed from: I */
    public InterfaceC11727B f49606I;

    /* renamed from: J */
    public int f49607J;

    /* renamed from: K */
    public int f49608K;

    /* renamed from: L */
    public Drawable f49609L;

    /* renamed from: M */
    public int f49610M;

    /* renamed from: N */
    public boolean f49611N;

    /* renamed from: O */
    public CharSequence f49612O;

    /* renamed from: P */
    public int f49613P;

    /* renamed from: Q */
    public boolean f49614Q;

    /* renamed from: R */
    public boolean f49615R;

    /* renamed from: S */
    public boolean f49616S;

    /* renamed from: T */
    public boolean f49617T;

    /* renamed from: m */
    public final ViewOnClickListenerC11767z f49618m;

    /* renamed from: n */
    public final AspectRatioFrameLayout f49619n;

    /* renamed from: o */
    public final View f49620o;

    /* renamed from: p */
    public final View f49621p;

    /* renamed from: q */
    public final boolean f49622q;

    /* renamed from: r */
    public final C11728C f49623r;

    /* renamed from: s */
    public final ImageView f49624s;

    /* renamed from: t */
    public final ImageView f49625t;

    /* renamed from: u */
    public final SubtitleView f49626u;

    /* renamed from: v */
    public final View f49627v;

    /* renamed from: w */
    public final TextView f49628w;

    /* renamed from: x */
    public final C11760s f49629x;

    /* renamed from: y */
    public final FrameLayout f49630y;

    /* renamed from: z */
    public final FrameLayout f49631z;

    public C11729D(Context context) {
        super(context, null, 0);
        Class<ExoPlayer> cls;
        Object obj;
        Method method;
        int color;
        ViewOnClickListenerC11767z viewOnClickListenerC11767z = new ViewOnClickListenerC11767z(this);
        this.f49618m = viewOnClickListenerC11767z;
        this.f49598A = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.f49619n = null;
            this.f49620o = null;
            this.f49621p = null;
            this.f49622q = false;
            this.f49623r = null;
            this.f49624s = null;
            this.f49625t = null;
            this.f49626u = null;
            this.f49627v = null;
            this.f49628w = null;
            this.f49629x = null;
            this.f49630y = null;
            this.f49631z = null;
            this.f49599B = null;
            this.f49600C = null;
            this.f49601D = null;
            ImageView imageView = new ImageView(context);
            if (Build.VERSION.SDK_INT >= 23) {
                Resources resources = getResources();
                String str = AbstractC5617G.f22445a;
                imageView.setImageDrawable(resources.getDrawable(R.drawable.exo_edit_mode_logo, context.getTheme()));
                color = resources.getColor(R.color.exo_edit_mode_background_color, null);
                imageView.setBackgroundColor(color);
            } else {
                Resources resources2 = getResources();
                String str2 = AbstractC5617G.f22445a;
                imageView.setImageDrawable(resources2.getDrawable(R.drawable.exo_edit_mode_logo, context.getTheme()));
                imageView.setBackgroundColor(resources2.getColor(R.color.exo_edit_mode_background_color));
            }
            addView(imageView);
            return;
        }
        LayoutInflater.from(context).inflate(R.layout.exo_player_view, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.f49619n = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(0);
        }
        this.f49620o = findViewById(R.id.exo_shutter);
        if (aspectRatioFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            SurfaceView surfaceView = new SurfaceView(context);
            if (Build.VERSION.SDK_INT >= 34) {
                surfaceView.setSurfaceLifecycle(2);
            }
            this.f49621p = surfaceView;
            surfaceView.setLayoutParams(layoutParams);
            surfaceView.setOnClickListener(viewOnClickListenerC11767z);
            surfaceView.setClickable(false);
            aspectRatioFrameLayout.addView(surfaceView, 0);
        } else {
            this.f49621p = null;
        }
        this.f49622q = false;
        this.f49623r = Build.VERSION.SDK_INT == 34 ? new C11728C(0) : null;
        this.f49630y = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.f49631z = (FrameLayout) findViewById(R.id.exo_overlay);
        this.f49624s = (ImageView) findViewById(R.id.exo_image);
        this.f49608K = 0;
        try {
            cls = ExoPlayer.class;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            obj = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new InvocationHandler() { // from class: w3.y
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj2, Method method2, Object[] objArr) {
                    C11729D c11729d = C11729D.this;
                    c11729d.getClass();
                    if (!method2.getName().equals("onImageAvailable")) {
                        return null;
                    }
                    c11729d.f49598A.post(new RunnableC11039R0(c11729d, 7, (Bitmap) objArr[1]));
                    return null;
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            obj = null;
            method = null;
        }
        this.f49599B = cls;
        this.f49600C = method;
        this.f49601D = obj;
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.f49625t = imageView2;
        this.f49607J = imageView2 != null ? 1 : 0;
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.f49626u = subtitleView;
        if (subtitleView != null) {
            subtitleView.m10608a();
            subtitleView.m10609b();
        }
        View findViewById = findViewById(R.id.exo_buffering);
        this.f49627v = findViewById;
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        this.f49610M = 0;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.f49628w = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C11760s c11760s = (C11760s) findViewById(R.id.exo_controller);
        View findViewById2 = findViewById(R.id.exo_controller_placeholder);
        if (c11760s != null) {
            this.f49629x = c11760s;
        } else if (findViewById2 != null) {
            C11760s c11760s2 = new C11760s(context);
            this.f49629x = c11760s2;
            c11760s2.setId(R.id.exo_controller);
            c11760s2.setLayoutParams(findViewById2.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById2.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById2);
            viewGroup.removeView(findViewById2);
            viewGroup.addView(c11760s2, indexOfChild);
        } else {
            this.f49629x = null;
        }
        C11760s c11760s3 = this.f49629x;
        this.f49613P = c11760s3 != null ? 5000 : 0;
        this.f49616S = true;
        this.f49614Q = true;
        this.f49615R = true;
        this.f49603F = c11760s3 != null;
        if (c11760s3 != null) {
            C11765x c11765x = c11760s3.f49828m;
            int i8 = c11765x.f49893z;
            if (i8 != 3 && i8 != 2) {
                c11765x.m19006f();
                c11765x.m19009i(2);
            }
            C11760s c11760s4 = this.f49629x;
            ViewOnClickListenerC11767z viewOnClickListenerC11767z2 = this.f49618m;
            c11760s4.getClass();
            viewOnClickListenerC11767z2.getClass();
            c11760s4.f49846v.add(viewOnClickListenerC11767z2);
        }
        setClickable(true);
        m18950l();
    }

    /* renamed from: a */
    public static void m18939a(C11729D c11729d, Bitmap bitmap) {
        c11729d.getClass();
        c11729d.setImage(new BitmapDrawable(c11729d.getResources(), bitmap));
        InterfaceC4684e0 interfaceC4684e0 = c11729d.f49602E;
        if (interfaceC4684e0 != null && interfaceC4684e0.mo5680Q0(30) && interfaceC4684e0.mo5663I().m7822a(2)) {
            return;
        }
        ImageView imageView = c11729d.f49624s;
        if (imageView != null) {
            imageView.setVisibility(0);
            c11729d.m18953o();
        }
        View view = c11729d.f49620o;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.f49624s;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        m18953o();
    }

    private void setImageOutput(InterfaceC4684e0 interfaceC4684e0) {
        Class cls = this.f49599B;
        if (cls == null || !cls.isAssignableFrom(interfaceC4684e0.getClass())) {
            return;
        }
        try {
            Method method = this.f49600C;
            method.getClass();
            Object obj = this.f49601D;
            obj.getClass();
            method.invoke(interfaceC4684e0, obj);
        } catch (IllegalAccessException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* renamed from: b */
    public final boolean m18940b() {
        InterfaceC4684e0 interfaceC4684e0 = this.f49602E;
        return interfaceC4684e0 != null && this.f49601D != null && interfaceC4684e0.mo5680Q0(30) && interfaceC4684e0.mo5663I().m7822a(4);
    }

    /* renamed from: c */
    public final void m18941c() {
        ImageView imageView = this.f49624s;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
        }
    }

    /* renamed from: d */
    public final boolean m18942d() {
        InterfaceC4684e0 interfaceC4684e0 = this.f49602E;
        return interfaceC4684e0 != null && interfaceC4684e0.mo5680Q0(16) && this.f49602E.mo5732r() && this.f49602E.mo5653D();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C11728C c11728c;
        SurfaceSyncGroup surfaceSyncGroup;
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT != 34 || (c11728c = this.f49623r) == null || !this.f49617T || (surfaceSyncGroup = (SurfaceSyncGroup) c11728c.f49597n) == null) {
            return;
        }
        surfaceSyncGroup.markSyncReady();
        c11728c.f49597n = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        InterfaceC4684e0 interfaceC4684e0 = this.f49602E;
        if (interfaceC4684e0 != null && interfaceC4684e0.mo5680Q0(16) && this.f49602E.mo5732r()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z8 = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        C11760s c11760s = this.f49629x;
        if (z8 && m18954p() && !c11760s.m18985j()) {
            m18943e(true);
            return true;
        }
        if ((m18954p() && c11760s.m18979d(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            m18943e(true);
            return true;
        }
        if (z8 && m18954p()) {
            m18943e(true);
        }
        return false;
    }

    /* renamed from: e */
    public final void m18943e(boolean z8) {
        if (!(m18942d() && this.f49615R) && m18954p()) {
            C11760s c11760s = this.f49629x;
            boolean z9 = c11760s.m18985j() && c11760s.getShowTimeoutMs() <= 0;
            boolean m18945g = m18945g();
            if (z8 || z9 || m18945g) {
                m18946h(m18945g);
            }
        }
    }

    /* renamed from: f */
    public final boolean m18944f(Drawable drawable) {
        ImageView imageView = this.f49625t;
        if (imageView != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float f8 = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.f49607J == 2) {
                    f8 = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                AspectRatioFrameLayout aspectRatioFrameLayout = this.f49619n;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(f8);
                }
                imageView.setScaleType(scaleType);
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m18945g() {
        InterfaceC4684e0 interfaceC4684e0 = this.f49602E;
        if (interfaceC4684e0 == null) {
            return true;
        }
        int mo5700b = interfaceC4684e0.mo5700b();
        if (!this.f49614Q) {
            return false;
        }
        if (this.f49602E.mo5680Q0(17) && this.f49602E.mo5733r0().m7797p()) {
            return false;
        }
        if (mo5700b != 1 && mo5700b != 4) {
            InterfaceC4684e0 interfaceC4684e02 = this.f49602E;
            interfaceC4684e02.getClass();
            if (interfaceC4684e02.mo5653D()) {
                return false;
            }
        }
        return true;
    }

    public List<C4674Z> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f49631z;
        if (frameLayout != null) {
            arrayList.add(new C4674Z(frameLayout));
        }
        C11760s c11760s = this.f49629x;
        if (c11760s != null) {
            arrayList.add(new C4674Z(c11760s));
        }
        return AbstractC8318Q.m13922p(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.f49630y;
        AbstractC3489c.m6428H(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public int getArtworkDisplayMode() {
        return this.f49607J;
    }

    public boolean getControllerAutoShow() {
        return this.f49614Q;
    }

    public boolean getControllerHideOnTouch() {
        return this.f49616S;
    }

    public int getControllerShowTimeoutMs() {
        return this.f49613P;
    }

    public Drawable getDefaultArtwork() {
        return this.f49609L;
    }

    public int getImageDisplayMode() {
        return this.f49608K;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f49631z;
    }

    public InterfaceC4684e0 getPlayer() {
        return this.f49602E;
    }

    public int getResizeMode() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f49619n;
        AbstractC3489c.m6427G(aspectRatioFrameLayout);
        return aspectRatioFrameLayout.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f49626u;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.f49607J != 0;
    }

    public boolean getUseController() {
        return this.f49603F;
    }

    public View getVideoSurfaceView() {
        return this.f49621p;
    }

    /* renamed from: h */
    public final void m18946h(boolean z8) {
        if (m18954p()) {
            int i8 = z8 ? 0 : this.f49613P;
            C11760s c11760s = this.f49629x;
            c11760s.setShowTimeoutMs(i8);
            C11765x c11765x = c11760s.f49828m;
            C11760s c11760s2 = c11765x.f49868a;
            if (!c11760s2.m18987l()) {
                c11760s2.setVisibility(0);
                c11760s2.m18988m();
                ImageView imageView = c11760s2.f49786G;
                if (imageView != null) {
                    imageView.requestFocus();
                }
            }
            c11765x.m19010k();
        }
    }

    /* renamed from: i */
    public final void m18947i() {
        if (!m18954p() || this.f49602E == null) {
            return;
        }
        C11760s c11760s = this.f49629x;
        if (!c11760s.m18985j()) {
            m18943e(true);
        } else if (this.f49616S) {
            c11760s.m18982g();
        }
    }

    /* renamed from: j */
    public final void m18948j() {
        InterfaceC4684e0 interfaceC4684e0 = this.f49602E;
        C4657H0 mo5685T = interfaceC4684e0 != null ? interfaceC4684e0.mo5685T() : C4657H0.f18078d;
        int i8 = mo5685T.f18082a;
        int i9 = mo5685T.f18083b;
        float f8 = this.f49622q ? 0.0f : (i9 == 0 || i8 == 0) ? 0.0f : (i8 * mo5685T.f18084c) / i9;
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f49619n;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (r5.f49602E.mo5653D() == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18949k() {
        boolean z8;
        View view = this.f49627v;
        if (view != null) {
            InterfaceC4684e0 interfaceC4684e0 = this.f49602E;
            if (interfaceC4684e0 != null && interfaceC4684e0.mo5700b() == 2) {
                int i8 = this.f49610M;
                z8 = true;
                if (i8 != 2) {
                    if (i8 == 1) {
                    }
                }
                view.setVisibility(z8 ? 0 : 8);
            }
            z8 = false;
            view.setVisibility(z8 ? 0 : 8);
        }
    }

    /* renamed from: l */
    public final void m18950l() {
        C11760s c11760s = this.f49629x;
        if (c11760s == null || !this.f49603F) {
            setContentDescription(null);
        } else if (c11760s.m18985j()) {
            setContentDescription(this.f49616S ? getResources().getString(R.string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(R.string.exo_controls_show));
        }
    }

    /* renamed from: m */
    public final void m18951m() {
        TextView textView = this.f49628w;
        if (textView != null) {
            CharSequence charSequence = this.f49612O;
            if (charSequence != null) {
                textView.setText(charSequence);
                textView.setVisibility(0);
            } else {
                InterfaceC4684e0 interfaceC4684e0 = this.f49602E;
                if (interfaceC4684e0 != null) {
                    interfaceC4684e0.mo5724n();
                }
                textView.setVisibility(8);
            }
        }
    }

    /* renamed from: n */
    public final void m18952n(boolean z8) {
        byte[] bArr;
        Drawable drawable;
        InterfaceC4684e0 interfaceC4684e0 = this.f49602E;
        boolean z9 = false;
        boolean z10 = (interfaceC4684e0 == null || !interfaceC4684e0.mo5680Q0(30) || interfaceC4684e0.mo5663I().f18708a.isEmpty()) ? false : true;
        boolean z11 = this.f49611N;
        ImageView imageView = this.f49625t;
        View view = this.f49620o;
        if (!z11 && (!z10 || z8)) {
            if (imageView != null) {
                imageView.setImageResource(android.R.color.transparent);
                imageView.setVisibility(4);
            }
            if (view != null) {
                view.setVisibility(0);
            }
            m18941c();
        }
        if (z10) {
            InterfaceC4684e0 interfaceC4684e02 = this.f49602E;
            boolean z12 = interfaceC4684e02 != null && interfaceC4684e02.mo5680Q0(30) && interfaceC4684e02.mo5663I().m7822a(2);
            boolean m18940b = m18940b();
            if (!z12 && !m18940b) {
                if (view != null) {
                    view.setVisibility(0);
                }
                m18941c();
            }
            ImageView imageView2 = this.f49624s;
            boolean z13 = (view == null || view.getVisibility() != 4 || imageView2 == null || (drawable = imageView2.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
            if (m18940b && !z12 && z13) {
                if (view != null) {
                    view.setVisibility(0);
                }
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    m18953o();
                }
            } else if (z12 && !m18940b && z13) {
                m18941c();
            }
            if (!z12 && !m18940b && this.f49607J != 0) {
                AbstractC3489c.m6427G(imageView);
                if (interfaceC4684e0 != null && interfaceC4684e0.mo5680Q0(18) && (bArr = interfaceC4684e0.mo5664I0().f18219k) != null) {
                    z9 = m18944f(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                }
                if (z9 || m18944f(this.f49609L)) {
                    return;
                }
            }
            if (imageView != null) {
                imageView.setImageResource(android.R.color.transparent);
                imageView.setVisibility(4);
            }
        }
    }

    /* renamed from: o */
    public final void m18953o() {
        Drawable drawable;
        AspectRatioFrameLayout aspectRatioFrameLayout;
        ImageView imageView = this.f49624s;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float f8 = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.f49608K == 1) {
            f8 = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (imageView.getVisibility() == 0 && (aspectRatioFrameLayout = this.f49619n) != null) {
            aspectRatioFrameLayout.setAspectRatio(f8);
        }
        imageView.setScaleType(scaleType);
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m18954p() || this.f49602E == null) {
            return false;
        }
        m18943e(true);
        return true;
    }

    /* renamed from: p */
    public final boolean m18954p() {
        if (!this.f49603F) {
            return false;
        }
        AbstractC3489c.m6427G(this.f49629x);
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        m18947i();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i8) {
        AbstractC3489c.m6426F(i8 == 0 || this.f49625t != null);
        if (this.f49607J != i8) {
            this.f49607J = i8;
            m18952n(false);
        }
    }

    public void setAspectRatioListener(InterfaceC11742a interfaceC11742a) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f49619n;
        AbstractC3489c.m6427G(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setAspectRatioListener(interfaceC11742a);
    }

    public void setControllerAnimationEnabled(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setAnimationEnabled(z8);
    }

    public void setControllerAutoShow(boolean z8) {
        this.f49614Q = z8;
    }

    public void setControllerHideDuringAds(boolean z8) {
        this.f49615R = z8;
    }

    public void setControllerHideOnTouch(boolean z8) {
        AbstractC3489c.m6427G(this.f49629x);
        this.f49616S = z8;
        m18950l();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(InterfaceC11750i interfaceC11750i) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        this.f49606I = null;
        c11760s.setOnFullScreenModeChangedListener(interfaceC11750i);
    }

    public void setControllerShowTimeoutMs(int i8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        this.f49613P = i8;
        if (c11760s.m18985j()) {
            m18946h(m18945g());
        }
    }

    public void setControllerVisibilityListener(InterfaceC11726A interfaceC11726A) {
        this.f49604G = interfaceC11726A;
        if (interfaceC11726A != null) {
            setControllerVisibilityListener((InterfaceC11759r) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        AbstractC3489c.m6426F(this.f49628w != null);
        this.f49612O = charSequence;
        m18951m();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f49609L != drawable) {
            this.f49609L = drawable;
            m18952n(false);
        }
    }

    public void setEnableComposeSurfaceSyncWorkaround(boolean z8) {
        this.f49617T = z8;
    }

    public void setErrorMessageProvider(InterfaceC4705p interfaceC4705p) {
        if (interfaceC4705p != null) {
            m18951m();
        }
    }

    public void setFullscreenButtonClickListener(InterfaceC11727B interfaceC11727B) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        this.f49606I = interfaceC11727B;
        c11760s.setOnFullScreenModeChangedListener(this.f49618m);
    }

    public void setFullscreenButtonState(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.m18990o(z8);
    }

    public void setImageDisplayMode(int i8) {
        AbstractC3489c.m6426F(this.f49624s != null);
        if (this.f49608K != i8) {
            this.f49608K = i8;
            m18953o();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z8) {
        if (this.f49611N != z8) {
            this.f49611N = z8;
            m18952n(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e0, code lost:
    
        if (r3 != false) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setPlayer(InterfaceC4684e0 interfaceC4684e0) {
        boolean z8 = true;
        AbstractC3489c.m6426F(Looper.myLooper() == Looper.getMainLooper());
        AbstractC3489c.m6489z(interfaceC4684e0 == null || interfaceC4684e0.mo5684S0() == Looper.getMainLooper());
        InterfaceC4684e0 interfaceC4684e02 = this.f49602E;
        if (interfaceC4684e02 == interfaceC4684e0) {
            return;
        }
        View view = this.f49621p;
        ViewOnClickListenerC11767z viewOnClickListenerC11767z = this.f49618m;
        if (interfaceC4684e02 != null) {
            interfaceC4684e02.mo5738u(viewOnClickListenerC11767z);
            if (interfaceC4684e02.mo5680Q0(27)) {
                if (view instanceof TextureView) {
                    interfaceC4684e02.mo5683S((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    interfaceC4684e02.mo5717j0((SurfaceView) view);
                }
            }
            Class cls = this.f49599B;
            if (cls != null && cls.isAssignableFrom(interfaceC4684e02.getClass())) {
                try {
                    Method method = this.f49600C;
                    method.getClass();
                    method.invoke(interfaceC4684e02, null);
                } catch (IllegalAccessException | InvocationTargetException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        SubtitleView subtitleView = this.f49626u;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f49602E = interfaceC4684e0;
        boolean m18954p = m18954p();
        C11760s c11760s = this.f49629x;
        if (m18954p) {
            c11760s.setPlayer(interfaceC4684e0);
        }
        m18949k();
        m18951m();
        m18952n(true);
        if (interfaceC4684e0 == null) {
            if (c11760s != null) {
                c11760s.m18982g();
                return;
            }
            return;
        }
        if (interfaceC4684e0.mo5680Q0(27)) {
            if (view instanceof TextureView) {
                interfaceC4684e0.mo5658F0((TextureView) view);
            } else if (view instanceof SurfaceView) {
                interfaceC4684e0.mo5715i0((SurfaceView) view);
            }
            if (interfaceC4684e0.mo5680Q0(30)) {
                C4722x0 mo5663I = interfaceC4684e0.mo5663I();
                int i8 = 0;
                while (true) {
                    AbstractC8318Q abstractC8318Q = mo5663I.f18708a;
                    if (i8 >= abstractC8318Q.size()) {
                        z8 = false;
                        break;
                    } else if (((C4720w0) abstractC8318Q.get(i8)).f18698b.f18451c == 2 && ((C4720w0) abstractC8318Q.get(i8)).m7820c()) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            m18948j();
        }
        if (subtitleView != null && interfaceC4684e0.mo5680Q0(28)) {
            subtitleView.setCues(interfaceC4684e0.mo5681R().f21023a);
        }
        interfaceC4684e0.mo5656E0(viewOnClickListenerC11767z);
        setImageOutput(interfaceC4684e0);
        m18943e(false);
    }

    public void setRepeatToggleModes(int i8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setRepeatToggleModes(i8);
    }

    public void setResizeMode(int i8) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f49619n;
        AbstractC3489c.m6427G(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setResizeMode(i8);
    }

    public void setShowBuffering(int i8) {
        if (this.f49610M != i8) {
            this.f49610M = i8;
            m18949k();
        }
    }

    public void setShowFastForwardButton(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setShowFastForwardButton(z8);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setShowMultiWindowTimeBar(z8);
    }

    public void setShowNextButton(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setShowNextButton(z8);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setShowPlayButtonIfPlaybackIsSuppressed(z8);
    }

    public void setShowPreviousButton(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setShowPreviousButton(z8);
    }

    public void setShowRewindButton(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setShowRewindButton(z8);
    }

    public void setShowShuffleButton(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setShowShuffleButton(z8);
    }

    public void setShowSubtitleButton(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setShowSubtitleButton(z8);
    }

    public void setShowVrButton(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setShowVrButton(z8);
    }

    public void setShutterBackgroundColor(int i8) {
        View view = this.f49620o;
        if (view != null) {
            view.setBackgroundColor(i8);
        }
    }

    public void setTimeBarScrubbingEnabled(boolean z8) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        c11760s.setTimeBarScrubbingEnabled(z8);
    }

    @Deprecated
    public void setUseArtwork(boolean z8) {
        setArtworkDisplayMode(!z8 ? 1 : 0);
    }

    public void setUseController(boolean z8) {
        boolean z9 = true;
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6426F((z8 && c11760s == null) ? false : true);
        if (!z8 && !hasOnClickListeners()) {
            z9 = false;
        }
        setClickable(z9);
        if (this.f49603F == z8) {
            return;
        }
        this.f49603F = z8;
        if (m18954p()) {
            c11760s.setPlayer(this.f49602E);
        } else if (c11760s != null) {
            c11760s.m18982g();
            c11760s.setPlayer(null);
        }
        m18950l();
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        View view = this.f49621p;
        if (view instanceof SurfaceView) {
            view.setVisibility(i8);
        }
    }

    @Deprecated
    public void setControllerVisibilityListener(InterfaceC11759r interfaceC11759r) {
        C11760s c11760s = this.f49629x;
        AbstractC3489c.m6427G(c11760s);
        InterfaceC11759r interfaceC11759r2 = this.f49605H;
        if (interfaceC11759r2 == interfaceC11759r) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = c11760s.f49846v;
        if (interfaceC11759r2 != null) {
            copyOnWriteArrayList.remove(interfaceC11759r2);
        }
        this.f49605H = interfaceC11759r;
        if (interfaceC11759r != null) {
            copyOnWriteArrayList.add(interfaceC11759r);
            setControllerVisibilityListener((InterfaceC11726A) null);
        }
    }
}
