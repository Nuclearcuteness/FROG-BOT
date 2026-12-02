package p304j$.time.format;

import java.util.Iterator;
import java.util.Map;
import p304j$.time.chrono.C8416r;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.chrono.InterfaceC8410l;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;

/* renamed from: j$.time.format.r */
/* loaded from: classes2.dex */
public final class C8453r implements InterfaceC8440e {

    /* renamed from: a */
    public final InterfaceC8490o f36239a;

    /* renamed from: b */
    public final TextStyle f36240b;

    /* renamed from: c */
    public final C8430C f36241c;

    /* renamed from: d */
    public volatile C8445j f36242d;

    public C8453r(InterfaceC8490o interfaceC8490o, TextStyle textStyle, C8430C c8430c) {
        this.f36239a = interfaceC8490o;
        this.f36240b = textStyle;
        this.f36241c = c8430c;
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        String mo14274d;
        Long m14337a = c8461z.m14337a(this.f36239a);
        if (m14337a == null) {
            return false;
        }
        InterfaceC8409k interfaceC8409k = (InterfaceC8409k) c8461z.f36272a.mo14081w(AbstractC8491p.f36333b);
        DateTimeFormatter dateTimeFormatter = c8461z.f36273b;
        if (interfaceC8409k == null || interfaceC8409k == C8416r.f36142c) {
            mo14274d = this.f36241c.mo14274d(this.f36239a, m14337a.longValue(), this.f36240b, dateTimeFormatter.f36176b);
        } else {
            mo14274d = this.f36241c.mo14273c(interfaceC8409k, this.f36239a, m14337a.longValue(), this.f36240b, dateTimeFormatter.f36176b);
        }
        if (mo14274d != null) {
            sb.append(mo14274d);
            return true;
        }
        if (this.f36242d == null) {
            this.f36242d = new C8445j(this.f36239a, 1, 19, EnumC8434G.NORMAL);
        }
        return this.f36242d.mo14288o(c8461z, sb);
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        Iterator mo14276f;
        int length = charSequence.length();
        if (i8 < 0 || i8 > length) {
            throw new IndexOutOfBoundsException();
        }
        TextStyle textStyle = c8458w.f36265c ? this.f36240b : null;
        InterfaceC8409k m14332d = c8458w.m14332d();
        C8430C c8430c = this.f36241c;
        InterfaceC8490o interfaceC8490o = this.f36239a;
        DateTimeFormatter dateTimeFormatter = c8458w.f36263a;
        if (m14332d == null || m14332d == C8416r.f36142c) {
            mo14276f = c8430c.mo14276f(interfaceC8490o, textStyle, dateTimeFormatter.f36176b);
        } else {
            mo14276f = c8430c.mo14275e(m14332d, interfaceC8490o, textStyle, dateTimeFormatter.f36176b);
        }
        Iterator it = mo14276f;
        if (it != null) {
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                if (c8458w.m14336h(str, 0, charSequence, i8, str.length())) {
                    return c8458w.m14335g(this.f36239a, ((Long) entry.getValue()).longValue(), i8, str.length() + i8);
                }
            }
            if (interfaceC8490o == EnumC8476a.ERA && !c8458w.f36265c) {
                Iterator it2 = m14332d.mo14216O().iterator();
                while (it2.hasNext()) {
                    String obj = ((InterfaceC8410l) it2.next()).toString();
                    if (c8458w.m14336h(obj, 0, charSequence, i8, obj.length())) {
                        return c8458w.m14335g(this.f36239a, r7.getValue(), i8, obj.length() + i8);
                    }
                }
            }
            if (c8458w.f36265c) {
                return ~i8;
            }
        }
        if (this.f36242d == null) {
            this.f36242d = new C8445j(this.f36239a, 1, 19, EnumC8434G.NORMAL);
        }
        return this.f36242d.mo14289q(c8458w, charSequence, i8);
    }

    public final String toString() {
        TextStyle textStyle = TextStyle.FULL;
        InterfaceC8490o interfaceC8490o = this.f36239a;
        TextStyle textStyle2 = this.f36240b;
        if (textStyle2 == textStyle) {
            return "Text(" + interfaceC8490o + ")";
        }
        return "Text(" + interfaceC8490o + "," + textStyle2 + ")";
    }
}
