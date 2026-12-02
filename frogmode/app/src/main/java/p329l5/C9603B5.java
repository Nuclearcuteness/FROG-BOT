package p329l5;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.view.Display;
import p129P.AbstractC3487a;
import p188W.C5128c0;
import p195W6.AbstractC5444k;

/* renamed from: l5.B5 */
/* loaded from: classes3.dex */
public final class C9603B5 implements SensorEventListener {

    /* renamed from: a */
    public final /* synthetic */ C9811Y7 f40476a;

    /* renamed from: b */
    public final /* synthetic */ Display f40477b;

    public C9603B5(C9811Y7 c9811y7, Display display) {
        this.f40476a = c9811y7;
        this.f40477b = display;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        AbstractC5444k.m9028h(sensorEvent, "e");
        float[] fArr = sensorEvent.values;
        float f8 = fArr[0] / 9.80665f;
        float f9 = fArr[1] / 9.80665f;
        Display display = this.f40477b;
        int rotation = display != null ? display.getRotation() : 0;
        C9811Y7 c9811y7 = this.f40476a;
        c9811y7.getClass();
        float f10 = rotation != 1 ? rotation != 2 ? rotation != 3 ? f8 : f9 : -f8 : -f9;
        if (rotation != 1) {
            f8 = rotation != 2 ? rotation != 3 ? f9 : -f8 : -f9;
        }
        if (!c9811y7.f41655e) {
            c9811y7.f41653c = f10;
            c9811y7.f41654d = f8;
            c9811y7.f41655e = true;
        }
        float m6300D = AbstractC3487a.m6300D((f10 - c9811y7.f41653c) * 3.2f, -1.0f, 1.0f);
        float m6300D2 = AbstractC3487a.m6300D((f8 - c9811y7.f41654d) * 3.2f, -1.0f, 1.0f);
        C5128c0 c5128c0 = c9811y7.f41651a;
        float m8386f = ((m6300D - c5128c0.m8386f()) * 0.18f) + c5128c0.m8386f();
        C5128c0 c5128c02 = c9811y7.f41652b;
        float m8386f2 = ((m6300D2 - c5128c02.m8386f()) * 0.18f) + c5128c02.m8386f();
        if (Math.abs(m8386f - c5128c0.m8386f()) > 0.004f || Math.abs(m8386f2 - c5128c02.m8386f()) > 0.004f) {
            c5128c0.m8387g(m8386f);
            c5128c02.m8387g(m8386f2);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i8) {
    }
}
