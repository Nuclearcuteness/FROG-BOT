package p268f0;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p247c4.C6491A;

/* renamed from: f0.a */
/* loaded from: classes.dex */
public final class C7059a extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ C7060b f28397n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7072n f28398o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7069k f28399p;

    /* renamed from: q */
    public final /* synthetic */ String f28400q;

    /* renamed from: r */
    public final /* synthetic */ Object f28401r;

    /* renamed from: s */
    public final /* synthetic */ Object[] f28402s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7059a(C7060b c7060b, InterfaceC7072n interfaceC7072n, InterfaceC7069k interfaceC7069k, String str, Object obj, Object[] objArr) {
        super(0);
        this.f28397n = c7060b;
        this.f28398o = interfaceC7072n;
        this.f28399p = interfaceC7069k;
        this.f28400q = str;
        this.f28401r = obj;
        this.f28402s = objArr;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        boolean z8;
        C7060b c7060b = this.f28397n;
        InterfaceC7069k interfaceC7069k = c7060b.f28404n;
        InterfaceC7069k interfaceC7069k2 = this.f28399p;
        boolean z9 = true;
        if (interfaceC7069k != interfaceC7069k2) {
            c7060b.f28404n = interfaceC7069k2;
            z8 = true;
        } else {
            z8 = false;
        }
        String str = c7060b.f28405o;
        String str2 = this.f28400q;
        if (AbstractC5444k.m9023c(str, str2)) {
            z9 = z8;
        } else {
            c7060b.f28405o = str2;
        }
        c7060b.f28403m = this.f28398o;
        c7060b.f28406p = this.f28401r;
        c7060b.f28407q = this.f28402s;
        InterfaceC7068j interfaceC7068j = c7060b.f28408r;
        if (interfaceC7068j != null && z9) {
            ((C6491A) interfaceC7068j).m11290a0();
            c7060b.f28408r = null;
            c7060b.m12398a();
        }
        return C0900B.f3255a;
    }
}
