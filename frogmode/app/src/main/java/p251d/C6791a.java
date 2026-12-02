package p251d;

import android.window.BackEvent;
import p195W6.AbstractC5444k;

/* renamed from: d.a */
/* loaded from: classes3.dex */
public final class C6791a {

    /* renamed from: a */
    public static final C6791a f27232a = new C6791a();

    /* renamed from: a */
    public final BackEvent m12116a(float f8, float f9, float f10, int i8) {
        return new BackEvent(f8, f9, f10, i8);
    }

    /* renamed from: b */
    public final float m12117b(BackEvent backEvent) {
        AbstractC5444k.m9028h(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    /* renamed from: c */
    public final int m12118c(BackEvent backEvent) {
        AbstractC5444k.m9028h(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    /* renamed from: d */
    public final float m12119d(BackEvent backEvent) {
        AbstractC5444k.m9028h(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    /* renamed from: e */
    public final float m12120e(BackEvent backEvent) {
        AbstractC5444k.m9028h(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
