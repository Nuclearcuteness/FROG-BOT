package p125O4;

import com.anilili.data.model.StreamItem;
import java.util.Iterator;
import java.util.Map;
import p041E6.C0900B;
import p059G6.C1330h;
import p068H7.C1497g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.C3173d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9053G4;
import p333m0.AbstractC10102f;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: O4.z1 */
/* loaded from: classes3.dex */
public final class C3472z1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f12581q;

    /* renamed from: r */
    public final /* synthetic */ StreamItem f12582r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3472z1(StreamItem streamItem, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12582r = streamItem;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3472z1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3472z1(this.f12582r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12581q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C12472F c12472f = new C12472F();
        StreamItem streamItem = this.f12582r;
        c12472f.m19719i(streamItem.getUrl());
        Iterator it = ((C1330h) AbstractC3265D2.m5788S(streamItem.getReferer(), "FrogMode", streamItem.getHeaders(), false).entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
        }
        c12472f.m19715e("Range", "bytes=0-4095");
        C1497g m19712b = c12472f.m19712b();
        C12470D c12470d = AbstractC10102f.f43270b;
        if (c12470d == null) {
            AbstractC5444k.m9032l("httpClient");
            throw null;
        }
        C3173d c3173d = new C3173d(16);
        this.f12581q = 1;
        Object m15176g = AbstractC9053G4.m15176g(c12470d, m19712b, c3173d, this);
        return m15176g == enumC2975a ? enumC2975a : m15176g;
    }
}
