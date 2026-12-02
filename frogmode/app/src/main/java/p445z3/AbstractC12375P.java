package p445z3;

import android.os.Bundle;
import p195W6.AbstractC5444k;

/* renamed from: z3.P */
/* loaded from: classes.dex */
public abstract class AbstractC12375P {

    /* renamed from: b */
    public static final C12369J f52252b;

    /* renamed from: c */
    public static final C12368I f52253c;

    /* renamed from: d */
    public static final C12369J f52254d;

    /* renamed from: e */
    public static final C12368I f52255e;

    /* renamed from: f */
    public static final C12369J f52256f;

    /* renamed from: g */
    public static final C12368I f52257g;

    /* renamed from: h */
    public static final C12369J f52258h;

    /* renamed from: i */
    public static final C12368I f52259i;

    /* renamed from: j */
    public static final C12369J f52260j;

    /* renamed from: k */
    public static final C12368I f52261k;

    /* renamed from: a */
    public final boolean f52262a;

    static {
        boolean z8 = false;
        f52252b = new C12369J(2, z8);
        boolean z9 = true;
        f52253c = new C12368I(2, z9);
        f52254d = new C12369J(3, z8);
        f52255e = new C12368I(3, z9);
        f52256f = new C12369J(1, z8);
        f52257g = new C12368I(1, z9);
        f52258h = new C12369J(0, z8);
        f52259i = new C12368I(0, z9);
        f52260j = new C12369J(4, z9);
        f52261k = new C12368I(4, z9);
    }

    public AbstractC12375P(boolean z8) {
        this.f52262a = z8;
    }

    /* renamed from: a */
    public abstract Object mo19608a(String str, Bundle bundle);

    /* renamed from: b */
    public abstract String mo19609b();

    /* renamed from: c */
    public Object mo19610c(Object obj, String str) {
        return mo19611d(str);
    }

    /* renamed from: d */
    public abstract Object mo19611d(String str);

    /* renamed from: e */
    public abstract void mo19612e(Bundle bundle, String str, Object obj);

    /* renamed from: f */
    public boolean mo19613f(Object obj, Object obj2) {
        return AbstractC5444k.m9023c(obj, obj2);
    }

    public final String toString() {
        return mo19609b();
    }
}
