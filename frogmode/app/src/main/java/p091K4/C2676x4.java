package p091K4;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: K4.x4 */
/* loaded from: classes3.dex */
public final class C2676x4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f9580q;

    /* renamed from: r */
    public final /* synthetic */ List f9581r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2676x4(List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9581r = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2676x4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2676x4 c2676x4 = new C2676x4(this.f9581r, interfaceC2717d);
        c2676x4.f9580q = obj;
        return c2676x4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8;
        boolean z8;
        int i9 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f9580q;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        List<C2096H4> list = this.f9581r;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        for (C2096H4 c2096h4 : list) {
            AbstractC7635F.m13233n(interfaceC7631D);
            Integer num = new Integer(c2096h4.f7605a);
            AbstractC5444k.m9025e(messageDigest);
            String str = c2096h4.f7607c;
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10 += i9) {
                int i11 = i10 * 2;
                String substring = str.substring(i11, i11 + 2);
                AbstractC5444k.m9027g(substring, "substring(...)");
                AbstractC3487a.m6356w(16);
                bArr[i10] = (byte) Integer.parseInt(substring, 16);
            }
            boolean z9 = str.length() % 2 == i9;
            if (z9) {
                char m12355d1 = AbstractC7049p.m12355d1(str);
                AbstractC3487a.m6356w(16);
                int digit = Character.digit((int) m12355d1, 16);
                Integer valueOf = Integer.valueOf(digit);
                if (digit < 0) {
                    valueOf = null;
                }
                if (valueOf == null) {
                    throw new IllegalArgumentException("Char " + m12355d1 + " is not a digit in the given radix=16");
                }
                i8 = valueOf.intValue();
            } else {
                i8 = 0;
            }
            long j8 = 0;
            while (true) {
                messageDigest.reset();
                byte[] bytes = (c2096h4.f7606b + j8).getBytes(AbstractC7034a.f28352a);
                AbstractC5444k.m9027g(bytes, "getBytes(...)");
                byte[] digest = messageDigest.digest(bytes);
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        z8 = true;
                        break;
                    }
                    if (digest[i12] != bArr[i12]) {
                        z8 = false;
                        break;
                    }
                    i12++;
                }
                if (z8 && z9) {
                    z8 = ((digest[length] >>> 4) & 15) == i8;
                }
                if (z8) {
                    break;
                }
                j8++;
            }
            arrayList.add(new C0911j(num, new Long(j8)));
            i9 = 1;
        }
        return arrayList;
    }
}
