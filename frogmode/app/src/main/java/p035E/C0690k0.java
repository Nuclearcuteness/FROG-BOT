package p035E;

import java.util.Map;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p268f0.InterfaceC7069k;

/* renamed from: E.k0 */
/* loaded from: classes.dex */
public final class C0690k0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f2428n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7069k f2429o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0690k0(InterfaceC7069k interfaceC7069k, int i8) {
        super(1);
        this.f2428n = i8;
        this.f2429o = interfaceC7069k;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f2428n) {
            case 0:
                InterfaceC7069k interfaceC7069k = this.f2429o;
                return Boolean.valueOf(interfaceC7069k != null ? interfaceC7069k.mo1553a(obj) : true);
            default:
                return new C0696n0(this.f2429o, (Map) obj);
        }
    }
}
