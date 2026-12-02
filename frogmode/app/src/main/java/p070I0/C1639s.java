package p070I0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import p091K4.C2503l;
import p093K6.InterfaceC2717d;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p342n0.C10243b;
import p350o0.C10334d;
import p431x7.C11928q;

/* renamed from: I0.s */
/* loaded from: classes.dex */
public final /* synthetic */ class C1639s extends AbstractC5442i implements InterfaceC5044e {

    /* renamed from: u */
    public final /* synthetic */ int f5705u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1639s(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f5705u = i10;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f5705u) {
            case 0:
                return Boolean.valueOf(C1660z.m3568g((C1660z) this.f22094n, (C10243b) obj, (C10334d) obj2));
            case 1:
                return ((C2503l) this.f22094n).m4737a((String) obj, (InterfaceC2717d) obj2);
            default:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                int intValue = ((Number) obj2).intValue();
                AbstractC5444k.m9028h(serialDescriptor, "p0");
                C11928q c11928q = (C11928q) this.f22094n;
                c11928q.getClass();
                boolean z8 = !serialDescriptor.mo15784l(intValue) && serialDescriptor.mo15783k(intValue).mo15781i();
                c11928q.f50391b = z8;
                return Boolean.valueOf(z8);
        }
    }
}
