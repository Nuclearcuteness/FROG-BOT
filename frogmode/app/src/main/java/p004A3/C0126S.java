package p004A3;

import java.util.ArrayList;
import java.util.List;
import p017C.C0412l;
import p035E.InterfaceC0658O;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p445z3.C12391m;

/* renamed from: A3.S */
/* loaded from: classes.dex */
public final class C0126S extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f500n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f501o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0126S(int i8, InterfaceC5122Z interfaceC5122Z) {
        super(0);
        this.f500n = i8;
        this.f501o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f500n) {
            case 0:
                List list = (List) this.f501o.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (AbstractC5444k.m9023c(((C12391m) obj).f52290n.f52355m, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 1:
                return new C0412l((InterfaceC5042c) this.f501o.getValue());
            default:
                return (InterfaceC0658O) ((InterfaceC5040a) this.f501o.getValue()).mo15a();
        }
    }
}
