package p064H2;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import java.util.concurrent.CopyOnWriteArrayList;
import p055G2.InterfaceC1198E;
import p055G2.RunnableC1218c;

/* renamed from: H2.l */
/* loaded from: classes3.dex */
public final class C1432l extends GLSurfaceView {

    /* renamed from: m */
    public final CopyOnWriteArrayList f4999m;

    /* renamed from: n */
    public final SensorManager f5000n;

    /* renamed from: o */
    public final Sensor f5001o;

    /* renamed from: p */
    public final C1424d f5002p;

    /* renamed from: q */
    public final Handler f5003q;

    /* renamed from: r */
    public final C1430j f5004r;

    /* renamed from: s */
    public SurfaceTexture f5005s;

    /* renamed from: t */
    public Surface f5006t;

    /* renamed from: u */
    public boolean f5007u;

    /* renamed from: v */
    public boolean f5008v;

    /* renamed from: w */
    public boolean f5009w;

    public C1432l(Context context) {
        super(context, null);
        this.f4999m = new CopyOnWriteArrayList();
        this.f5003q = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.f5000n = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f5001o = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        C1430j c1430j = new C1430j();
        this.f5004r = c1430j;
        C1431k c1431k = new C1431k(this, c1430j);
        View.OnTouchListener viewOnTouchListenerC1433m = new ViewOnTouchListenerC1433m(context, c1431k);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.f5002p = new C1424d(windowManager.getDefaultDisplay(), viewOnTouchListenerC1433m, c1431k);
        this.f5007u = true;
        setEGLContextClientVersion(2);
        setRenderer(c1431k);
        setOnTouchListener(viewOnTouchListenerC1433m);
    }

    /* renamed from: a */
    public final void m3135a() {
        boolean z8 = this.f5007u && this.f5008v;
        Sensor sensor = this.f5001o;
        if (sensor == null || z8 == this.f5009w) {
            return;
        }
        C1424d c1424d = this.f5002p;
        SensorManager sensorManager = this.f5000n;
        if (z8) {
            sensorManager.registerListener(c1424d, sensor, 0);
        } else {
            sensorManager.unregisterListener(c1424d);
        }
        this.f5009w = z8;
    }

    public InterfaceC1421a getCameraMotionListener() {
        return this.f5004r;
    }

    public InterfaceC1198E getVideoFrameMetadataListener() {
        return this.f5004r;
    }

    public Surface getVideoSurface() {
        return this.f5006t;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5003q.post(new RunnableC1218c(2, this));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.f5008v = false;
        m3135a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.f5008v = true;
        m3135a();
    }

    public void setDefaultStereoMode(int i8) {
        this.f5004r.f4985w = i8;
    }

    public void setUseSensorRotation(boolean z8) {
        this.f5007u = z8;
        m3135a();
    }
}
