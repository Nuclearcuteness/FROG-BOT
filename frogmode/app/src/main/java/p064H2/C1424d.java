package p064H2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import p029D2.C0575p;

/* renamed from: H2.d */
/* loaded from: classes3.dex */
public final class C1424d implements SensorEventListener {

    /* renamed from: a */
    public final float[] f4946a = new float[16];

    /* renamed from: b */
    public final float[] f4947b = new float[16];

    /* renamed from: c */
    public final float[] f4948c = new float[16];

    /* renamed from: d */
    public final float[] f4949d = new float[3];

    /* renamed from: e */
    public final Display f4950e;

    /* renamed from: f */
    public final InterfaceC1423c[] f4951f;

    /* renamed from: g */
    public boolean f4952g;

    public C1424d(Display display, InterfaceC1423c... interfaceC1423cArr) {
        this.f4950e = display;
        this.f4951f = interfaceC1423cArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i8;
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f4946a;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f4950e.getRotation();
        float[] fArr3 = this.f4947b;
        if (rotation != 0) {
            int i9 = 129;
            if (rotation != 1) {
                i8 = 130;
                if (rotation != 2) {
                    if (rotation != 3) {
                        throw new IllegalStateException();
                    }
                    i9 = 130;
                    i8 = 1;
                }
            } else {
                i9 = 2;
                i8 = 129;
            }
            System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
            SensorManager.remapCoordinateSystem(fArr3, i9, i8, fArr2);
        }
        SensorManager.remapCoordinateSystem(fArr2, 1, 131, fArr3);
        float[] fArr4 = this.f4949d;
        SensorManager.getOrientation(fArr3, fArr4);
        float f8 = fArr4[2];
        Matrix.rotateM(fArr2, 0, 90.0f, 1.0f, 0.0f, 0.0f);
        boolean z8 = this.f4952g;
        float[] fArr5 = this.f4948c;
        if (!z8) {
            C0575p.m1416a(fArr5, fArr2);
            this.f4952g = true;
        }
        System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
        Matrix.multiplyMM(fArr2, 0, fArr3, 0, fArr5, 0);
        InterfaceC1423c[] interfaceC1423cArr = this.f4951f;
        for (int i10 = 0; i10 < 2; i10++) {
            interfaceC1423cArr[i10].mo3107a(f8, fArr2);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i8) {
    }
}
