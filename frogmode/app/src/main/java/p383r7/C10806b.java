package p383r7;

import java.util.List;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p398t7.C11137a;
import p398t7.C11143g;
import p414v7.C11589d0;

/* renamed from: r7.b */
/* loaded from: classes3.dex */
public final /* synthetic */ class C10806b implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f45993m;

    /* renamed from: n */
    public final /* synthetic */ C10807c f45994n;

    public /* synthetic */ C10806b(C10807c c10807c, int i8) {
        this.f45993m = i8;
        this.f45994n = c10807c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C11137a c11137a = (C11137a) obj;
        switch (this.f45993m) {
            case 0:
                AbstractC5444k.m9028h(c11137a, "$this$buildSerialDescriptor");
                C11137a.m18398a(c11137a, "type", C11589d0.f49224b);
                StringBuilder sb = new StringBuilder("kotlinx.serialization.Sealed<");
                C10807c c10807c = this.f45994n;
                sb.append(c10807c.f45995a.m9017c());
                sb.append('>');
                C11137a.m18398a(c11137a, "value", AbstractC10108l.m16112O(sb.toString(), C11143g.f47443f, new SerialDescriptor[0], new C10806b(c10807c, 1)));
                List list = c10807c.f45996b;
                AbstractC5444k.m9028h(list, "<set-?>");
                c11137a.f47415b = list;
                break;
            default:
                AbstractC5444k.m9028h(c11137a, "$this$buildSerialDescriptor");
                for (Map.Entry entry : this.f45994n.f45999e.entrySet()) {
                    C11137a.m18398a(c11137a, (String) entry.getKey(), ((KSerializer) entry.getValue()).getDescriptor());
                }
                break;
        }
        return C0900B.f3255a;
    }
}
