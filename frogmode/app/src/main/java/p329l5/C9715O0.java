package p329l5;

import android.content.Context;
import java.util.UUID;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7034a;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9053G4;
import p320k5.C9042F2;
import p320k5.C9466z1;
import p449z7.C12505z;

/* renamed from: l5.O0 */
/* loaded from: classes3.dex */
public final class C9715O0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f41044q;

    /* renamed from: r */
    public final /* synthetic */ C12505z f41045r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9715O0(Context context, C12505z c12505z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41044q = context;
        this.f41045r = c12505z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9715O0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9715O0(this.f41044q, this.f41045r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9466z1 c9466z1 = C9466z1.f39967a;
        Context context = this.f41044q;
        AbstractC5444k.m9028h(context, "context");
        C12505z c12505z = this.f41045r;
        AbstractC5444k.m9028h(c12505z, "url");
        if (c12505z.f52741j && c12505z.f52733b.length() == 0 && c12505z.f52734c.length() == 0) {
            C9042F2 c9042f2 = C9042F2.f37831a;
            String str = c12505z.f52740i;
            if (!C9042F2.m15152n(str)) {
                byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
                AbstractC5444k.m9027g(bytes, "getBytes(...)");
                String str2 = "audio-link:" + UUID.nameUUIDFromBytes(bytes);
                new C6491A(context, str2).m11282S(str);
                String m15179j = AbstractC9053G4.m15179j(str);
                if (m15179j.equals("Direct video")) {
                    m15179j = "Audio link";
                }
                return C9466z1.m15708h(str2, m15179j, "AUDIO", "", "", "", "Audio link", 0, 0, null, 896);
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
