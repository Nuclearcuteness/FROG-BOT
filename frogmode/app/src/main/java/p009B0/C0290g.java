package p009B0;

import android.view.MotionEvent;
import p333m0.AbstractC10102f;

/* renamed from: B0.g */
/* loaded from: classes3.dex */
public final class C0290g {

    /* renamed from: a */
    public static final C0290g f943a = new C0290g();

    /* renamed from: a */
    public final long m678a(MotionEvent motionEvent, int i8) {
        float rawX;
        float rawY;
        rawX = motionEvent.getRawX(i8);
        rawY = motionEvent.getRawY(i8);
        return AbstractC10102f.m16042I(rawX, rawY);
    }
}
