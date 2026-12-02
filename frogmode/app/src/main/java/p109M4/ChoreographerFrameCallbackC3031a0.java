package p109M4;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import androidx.lifecycle.InterfaceC6211e;
import androidx.lifecycle.InterfaceC6230w;
import com.anilili.MainActivity;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: M4.a0 */
/* loaded from: classes.dex */
public final class ChoreographerFrameCallbackC3031a0 implements InterfaceC6211e, Choreographer.FrameCallback {

    /* renamed from: m */
    public final float f10934m;

    /* renamed from: n */
    public final long f10935n;

    /* renamed from: o */
    public final Handler f10936o;

    /* renamed from: p */
    public final RunnableC3029Z f10937p;

    /* renamed from: q */
    public final RunnableC3029Z f10938q;

    /* renamed from: r */
    public long f10939r;

    /* renamed from: s */
    public long f10940s;

    /* renamed from: t */
    public long f10941t;

    /* renamed from: u */
    public long f10942u;

    /* renamed from: v */
    public boolean f10943v;

    /* renamed from: w */
    public boolean f10944w;

    /* JADX WARN: Type inference failed for: r5v7, types: [M4.Z] */
    /* JADX WARN: Type inference failed for: r5v8, types: [M4.Z] */
    public ChoreographerFrameCallbackC3031a0(MainActivity mainActivity) {
        float f8;
        Display defaultDisplay;
        Object systemService = mainActivity.getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            float refreshRate = defaultDisplay.getRefreshRate();
            Float valueOf = refreshRate >= 20.0f ? Float.valueOf(refreshRate) : null;
            if (valueOf != null) {
                f8 = valueOf.floatValue();
                this.f10934m = f8;
                this.f10935n = (long) (1.0E9d / f8);
                this.f10936o = new Handler(Looper.getMainLooper());
                final int i8 = 0;
                this.f10937p = new Runnable(this) { // from class: M4.Z

                    /* renamed from: n */
                    public final /* synthetic */ ChoreographerFrameCallbackC3031a0 f10932n;

                    {
                        this.f10932n = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i8) {
                            case 0:
                                this.f10932n.m5330d("completed", true);
                                break;
                            default:
                                ChoreographerFrameCallbackC3031a0 choreographerFrameCallbackC3031a0 = this.f10932n;
                                if (choreographerFrameCallbackC3031a0.f10944w) {
                                    choreographerFrameCallbackC3031a0.m5329a();
                                    break;
                                }
                                break;
                        }
                    }
                };
                final int i9 = 1;
                this.f10938q = new Runnable(this) { // from class: M4.Z

                    /* renamed from: n */
                    public final /* synthetic */ ChoreographerFrameCallbackC3031a0 f10932n;

                    {
                        this.f10932n = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                this.f10932n.m5330d("completed", true);
                                break;
                            default:
                                ChoreographerFrameCallbackC3031a0 choreographerFrameCallbackC3031a0 = this.f10932n;
                                if (choreographerFrameCallbackC3031a0.f10944w) {
                                    choreographerFrameCallbackC3031a0.m5329a();
                                    break;
                                }
                                break;
                        }
                    }
                };
            }
        }
        f8 = 60.0f;
        this.f10934m = f8;
        this.f10935n = (long) (1.0E9d / f8);
        this.f10936o = new Handler(Looper.getMainLooper());
        final int i82 = 0;
        this.f10937p = new Runnable(this) { // from class: M4.Z

            /* renamed from: n */
            public final /* synthetic */ ChoreographerFrameCallbackC3031a0 f10932n;

            {
                this.f10932n = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i82) {
                    case 0:
                        this.f10932n.m5330d("completed", true);
                        break;
                    default:
                        ChoreographerFrameCallbackC3031a0 choreographerFrameCallbackC3031a0 = this.f10932n;
                        if (choreographerFrameCallbackC3031a0.f10944w) {
                            choreographerFrameCallbackC3031a0.m5329a();
                            break;
                        }
                        break;
                }
            }
        };
        final int i92 = 1;
        this.f10938q = new Runnable(this) { // from class: M4.Z

            /* renamed from: n */
            public final /* synthetic */ ChoreographerFrameCallbackC3031a0 f10932n;

            {
                this.f10932n = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i92) {
                    case 0:
                        this.f10932n.m5330d("completed", true);
                        break;
                    default:
                        ChoreographerFrameCallbackC3031a0 choreographerFrameCallbackC3031a0 = this.f10932n;
                        if (choreographerFrameCallbackC3031a0.f10944w) {
                            choreographerFrameCallbackC3031a0.m5329a();
                            break;
                        }
                        break;
                }
            }
        };
    }

    /* renamed from: a */
    public final void m5329a() {
        if (this.f10943v) {
            return;
        }
        Handler handler = this.f10936o;
        handler.removeCallbacks(this.f10938q);
        this.f10943v = true;
        this.f10939r = 0L;
        this.f10940s = 0L;
        this.f10941t = 0L;
        this.f10942u = 0L;
        Choreographer.getInstance().postFrameCallback(this);
        handler.postDelayed(this.f10937p, 10000L);
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: b */
    public final void mo1348b(InterfaceC6230w interfaceC6230w) {
        AbstractC5444k.m9028h(interfaceC6230w, "owner");
        this.f10944w = true;
        m5329a();
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: c */
    public final /* synthetic */ void mo1349c(InterfaceC6230w interfaceC6230w) {
    }

    /* renamed from: d */
    public final void m5330d(String str, boolean z8) {
        if (this.f10943v) {
            this.f10943v = false;
            Handler handler = this.f10936o;
            handler.removeCallbacks(this.f10937p);
            Choreographer.getInstance().removeFrameCallback(this);
            C3057n0.m5402f(C3057n0.f11008a, "render", "jank.sample_completed", AbstractC1125G.m2226e0(new C0911j("reason", str), new C0911j("sampleWindowMs", 10000L), new C0911j("frames", Long.valueOf(this.f10940s)), new C0911j("jankFrames", Long.valueOf(this.f10941t)), new C0911j("maxFrameMs", Float.valueOf(this.f10942u / 1000000.0f)), new C0911j("refreshRate", Float.valueOf(this.f10934m))), 8);
            this.f10939r = 0L;
            if (z8 && this.f10944w) {
                handler.postDelayed(this.f10938q, 50000L);
            }
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j8) {
        if (this.f10943v) {
            long j9 = this.f10939r;
            this.f10939r = j8;
            if (j9 > 0) {
                this.f10940s++;
                long j10 = j8 - j9;
                long j11 = j10 >= 0 ? j10 : 0L;
                if (j11 > ((long) (this.f10935n * 2.0d))) {
                    this.f10941t++;
                    this.f10942u = Math.max(this.f10942u, j11);
                }
            }
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: e */
    public final /* synthetic */ void mo1350e(InterfaceC6230w interfaceC6230w) {
        AbstractC5147m.m8432c(interfaceC6230w);
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: m */
    public final void mo1351m(InterfaceC6230w interfaceC6230w) {
        this.f10944w = false;
        this.f10936o.removeCallbacks(this.f10938q);
        m5330d("paused", false);
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: q */
    public final void mo1352q(InterfaceC6230w interfaceC6230w) {
        AbstractC5444k.m9028h(interfaceC6230w, "owner");
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: t */
    public final /* synthetic */ void mo1353t(InterfaceC6230w interfaceC6230w) {
    }
}
