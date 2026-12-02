package p329l5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p320k5.C9352m4;
import p320k5.C9370o4;
import p320k5.C9379p4;

/* renamed from: l5.v2 */
/* loaded from: classes3.dex */
public final class C10017v2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ String f42953q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f42954r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10017v2(String str, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42953q = str;
        this.f42954r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10017v2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10017v2(this.f42953q, this.f42954r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9379p4 c9379p4 = C9379p4.f39575a;
        InterfaceC5122Z interfaceC5122Z = this.f42954r;
        List list = AbstractC9761T2.f41287a;
        String str = (String) interfaceC5122Z.getValue();
        String str2 = this.f42953q;
        synchronized (c9379p4) {
            AbstractC5444k.m9028h(str, "name");
            String obj2 = AbstractC7049p.m12337I1(AbstractC7049p.m12363l1(AbstractC7049p.m12333E1(str2).toString(), "\ufeff")).toString();
            if (obj2.length() > 2000000) {
                return "This playlist is too large to paste. Install it by URL.";
            }
            if (!AbstractC7056w.m12391I0(obj2, "#EXTM3U", false)) {
                return "Copy an M3U channel list, then paste it here.";
            }
            byte[] bytes = obj2.getBytes(AbstractC7034a.f28352a);
            AbstractC5444k.m9027g(bytes, "getBytes(...)");
            String str3 = "pasted-" + UUID.nameUUIDFromBytes(bytes);
            List list2 = C9379p4.f39580f;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (AbstractC5444k.m9023c(((C9370o4) it.next()).f39535a, str3)) {
                        return "That playlist is already installed.";
                    }
                }
            }
            String obj3 = AbstractC7049p.m12333E1(str).toString();
            if (AbstractC7049p.m12354c1(obj3)) {
                obj3 = "Pasted playlist";
            }
            C9370o4 c9370o4 = new C9370o4(str3, 16, obj3, "local:" + str3, "Custom");
            C9352m4 c9352m4 = C9352m4.f39410a;
            if (C9352m4.m15549B(obj2, c9370o4).isEmpty()) {
                return "This playlist contains no direct HTTPS channels.";
            }
            C6491A m15602f = C9379p4.m15602f(str3);
            if (m15602f == null) {
                return "Playlist storage is unavailable.";
            }
            try {
                m15602f.m11282S(obj2);
                C9379p4.f39580f = AbstractC1147p.m2318d1(C9379p4.f39580f, c9370o4);
                C9379p4.m15603g();
                return null;
            } catch (Exception unused) {
                return "Couldn't save this playlist on the device.";
            }
        }
    }
}
