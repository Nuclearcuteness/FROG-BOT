package p152R6;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import p050F6.AbstractC1153v;
import p195W6.AbstractC5444k;
import p243c0.C6445c;
import p259d7.AbstractC6904o;
import p259d7.C6899j;
import p259d7.InterfaceC6902m;

/* renamed from: R6.j */
/* loaded from: classes3.dex */
public final class C3998j implements InterfaceC6902m {

    /* renamed from: a */
    public final /* synthetic */ int f14685a;

    /* renamed from: b */
    public final Object f14686b;

    /* renamed from: c */
    public final Object f14687c;

    public /* synthetic */ C3998j(InterfaceC6902m interfaceC6902m, Object obj, int i8) {
        this.f14685a = i8;
        this.f14686b = interfaceC6902m;
        this.f14687c = obj;
    }

    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        switch (this.f14685a) {
            case 0:
                return new C3996h(this);
            case 1:
                ArrayList m12200C0 = AbstractC6904o.m12200C0((InterfaceC6902m) this.f14686b);
                AbstractC1153v.m2357t0((Comparator) this.f14687c, m12200C0);
                return m12200C0.iterator();
            case 2:
                return new C6899j(this);
            default:
                return new C6445c(this);
        }
    }

    public C3998j(File file) {
        this.f14685a = 0;
        EnumC3999k enumC3999k = EnumC3999k.f14688m;
        AbstractC5444k.m9028h(file, "start");
        this.f14686b = file;
        this.f14687c = enumC3999k;
    }
}
