package p050F6;

import java.util.ArrayList;
import java.util.Iterator;
import p259d7.AbstractC6904o;
import p259d7.C6892c;
import p259d7.InterfaceC6902m;
import p266e7.C7042i;

/* renamed from: F6.x */
/* loaded from: classes.dex */
public final class C1155x implements InterfaceC6902m {

    /* renamed from: a */
    public final /* synthetic */ int f3956a;

    /* renamed from: b */
    public final /* synthetic */ Object f3957b;

    public /* synthetic */ C1155x(int i8, Object obj) {
        this.f3956a = i8;
        this.f3957b = obj;
    }

    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        switch (this.f3956a) {
            case 0:
                return ((Iterable) this.f3957b).iterator();
            case 1:
                return (Iterator) this.f3957b;
            case 2:
                ArrayList m12200C0 = AbstractC6904o.m12200C0((C6892c) this.f3957b);
                AbstractC1153v.m2356s0(m12200C0);
                return m12200C0.iterator();
            default:
                return new C7042i((CharSequence) this.f3957b);
        }
    }
}
