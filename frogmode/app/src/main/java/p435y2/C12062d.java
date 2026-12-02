package p435y2;

import android.util.Base64;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import p083J5.AbstractC1943o;
import p246c3.AbstractC6486p;
import p246c3.C6488r;

/* renamed from: y2.d */
/* loaded from: classes3.dex */
public final class C12062d extends AbstractC1943o {

    /* renamed from: e */
    public boolean f50880e;

    /* renamed from: f */
    public UUID f50881f;

    /* renamed from: g */
    public byte[] f50882g;

    @Override // p083J5.AbstractC1943o
    /* renamed from: b */
    public final Object mo4005b() {
        UUID uuid = this.f50881f;
        byte[] m11242a = AbstractC6486p.m11242a(uuid, null, this.f50882g);
        byte[] bArr = this.f50882g;
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < bArr.length; i8 += 2) {
            sb.append((char) bArr[i8]);
        }
        String sb2 = sb.toString();
        byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
        byte b8 = decode[0];
        decode[0] = decode[3];
        decode[3] = b8;
        byte b9 = decode[1];
        decode[1] = decode[2];
        decode[2] = b9;
        byte b10 = decode[4];
        decode[4] = decode[5];
        decode[5] = b10;
        byte b11 = decode[6];
        decode[6] = decode[7];
        decode[7] = b11;
        return new C12059a(uuid, m11242a, new C6488r[]{new C6488r(true, null, 8, decode, 0, 0, null)});
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: d */
    public final boolean mo4007d(String str) {
        return "ProtectionHeader".equals(str);
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: f */
    public final void mo4009f(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f50880e = false;
        }
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: j */
    public final void mo4010j(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f50880e = true;
            String attributeValue = xmlPullParser.getAttributeValue(null, "SystemID");
            if (attributeValue.charAt(0) == '{' && attributeValue.charAt(attributeValue.length() - 1) == '}') {
                attributeValue = attributeValue.substring(1, attributeValue.length() - 1);
            }
            this.f50881f = UUID.fromString(attributeValue);
        }
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: k */
    public final void mo4011k(XmlPullParser xmlPullParser) {
        if (this.f50880e) {
            this.f50882g = Base64.decode(xmlPullParser.getText(), 0);
        }
    }
}
