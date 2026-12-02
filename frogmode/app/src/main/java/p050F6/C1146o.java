package p050F6;

import java.util.Iterator;
import p111M6.AbstractC3102h;
import p129P.AbstractC3487a;
import p152R6.C4001m;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p259d7.InterfaceC6902m;

/* renamed from: F6.o */
/* loaded from: classes3.dex */
public final class C1146o implements InterfaceC6902m {

    /* renamed from: a */
    public final /* synthetic */ int f3952a;

    /* renamed from: b */
    public final Object f3953b;

    public /* synthetic */ C1146o(int i8, Object obj) {
        this.f3952a = i8;
        this.f3953b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Iterator] */
    /* renamed from: c */
    private final Iterator m2290c() {
        return this.f3953b;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [M6.h, V6.e] */
    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        switch (this.f3952a) {
            case 0:
                return AbstractC5444k.m9030j((Object[]) this.f3953b);
            case 1:
                return new C4001m(this);
            case 2:
                return AbstractC3487a.m6316V((AbstractC3102h) this.f3953b);
            default:
                return m2290c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1146o(InterfaceC5044e interfaceC5044e) {
        this.f3952a = 2;
        this.f3953b = (AbstractC3102h) interfaceC5044e;
    }
}
