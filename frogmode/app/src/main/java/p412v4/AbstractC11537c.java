package p412v4;

import android.graphics.Bitmap;
import p041E6.C0907f;
import p293h7.AbstractC7655P;
import p302i7.C8383e;
import p340m7.AbstractC10217o;
import p357o7.C10363e;
import p357o7.ExecutorC10362d;
import p380r4.C10775b;
import p380r4.C10781h;
import p380r4.EnumC10774a;
import p389s4.C10881c;
import p389s4.EnumC10882d;
import p404u4.C11310c;
import p404u4.InterfaceC11312e;

/* renamed from: v4.c */
/* loaded from: classes.dex */
public abstract class AbstractC11537c {

    /* renamed from: a */
    public static final C10775b f49122a;

    static {
        C10363e c10363e = AbstractC7655P.f31475a;
        C8383e c8383e = AbstractC10217o.f43607a.f36049r;
        ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
        C11310c c11310c = InterfaceC11312e.f48033a;
        EnumC10882d enumC10882d = EnumC10882d.f46286o;
        Bitmap.Config config = AbstractC11539e.f49125b;
        EnumC10774a enumC10774a = EnumC10774a.f45848o;
        f49122a = new C10775b(c8383e, executorC10362d, executorC10362d, executorC10362d, c11310c, enumC10882d, config, true, false, null, null, null, enumC10774a, enumC10774a, enumC10774a);
    }

    /* renamed from: a */
    public static final boolean m18812a(C10781h c10781h) {
        int ordinal = c10781h.f45911g.ordinal();
        if (ordinal == 0) {
            return false;
        }
        if (ordinal == 1) {
            return true;
        }
        if (ordinal == 2) {
            return c10781h.f45903A.f45869a == null && (c10781h.f45928x instanceof C10881c);
        }
        throw new C0907f();
    }
}
