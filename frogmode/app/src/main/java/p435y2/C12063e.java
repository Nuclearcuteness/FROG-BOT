package p435y2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import org.xmlpull.v1.XmlPullParser;
import p003A2.C0033C0;
import p072I2.AbstractC1730b;
import p083J5.AbstractC1943o;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5623f;

/* renamed from: y2.e */
/* loaded from: classes3.dex */
public final class C12063e extends AbstractC1943o {

    /* renamed from: e */
    public C4711s f50883e;

    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m19223p(String str) {
        byte[][] bArr;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            byte[] m9317w = AbstractC5617G.m9317w(str);
            byte[] bArr2 = AbstractC5623f.f22470a;
            if (m9317w.length > 4) {
                for (int i8 = 0; i8 < 4; i8++) {
                    if (m9317w[i8] == AbstractC5623f.f22470a[i8]) {
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int i9 = 0;
                do {
                    arrayList2.add(Integer.valueOf(i9));
                    i9 += 4;
                    int length = m9317w.length - 4;
                    while (true) {
                        if (i9 > length) {
                            i9 = -1;
                            break;
                        }
                        if (m9317w.length - i9 > 4) {
                            for (int i10 = 0; i10 < 4; i10++) {
                                if (m9317w[i9 + i10] != AbstractC5623f.f22470a[i10]) {
                                    break;
                                }
                            }
                            break;
                        }
                        i9++;
                    }
                } while (i9 != -1);
                byte[][] bArr3 = new byte[arrayList2.size()][];
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    int intValue = ((Integer) arrayList2.get(i11)).intValue();
                    int intValue2 = (i11 < arrayList2.size() + (-1) ? ((Integer) arrayList2.get(i11 + 1)).intValue() : m9317w.length) - intValue;
                    byte[] bArr4 = new byte[intValue2];
                    System.arraycopy(m9317w, intValue, bArr4, 0, intValue2);
                    bArr3[i11] = bArr4;
                    i11++;
                }
                bArr = bArr3;
                if (bArr != null) {
                    arrayList.add(m9317w);
                    return arrayList;
                }
                Collections.addAll(arrayList, bArr);
            }
            bArr = null;
            if (bArr != null) {
            }
        }
        return arrayList;
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: b */
    public final Object mo4005b() {
        return this.f50883e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    @Override // p083J5.AbstractC1943o
    /* renamed from: j */
    public final void mo4010j(XmlPullParser xmlPullParser) {
        int i8;
        C4709r c4709r = new C4709r();
        String attributeValue = xmlPullParser.getAttributeValue(null, "FourCC");
        if (attributeValue == null) {
            throw new C0033C0("FourCC", 2);
        }
        String str = (attributeValue.equalsIgnoreCase("H264") || attributeValue.equalsIgnoreCase("X264") || attributeValue.equalsIgnoreCase("AVC1") || attributeValue.equalsIgnoreCase("DAVC")) ? "video/avc" : (attributeValue.equalsIgnoreCase("AAC") || attributeValue.equalsIgnoreCase("AACL") || attributeValue.equalsIgnoreCase("AACH") || attributeValue.equalsIgnoreCase("AACP")) ? "audio/mp4a-latm" : (attributeValue.equalsIgnoreCase("TTML") || attributeValue.equalsIgnoreCase("DFXP")) ? "application/ttml+xml" : (attributeValue.equalsIgnoreCase("ac-3") || attributeValue.equalsIgnoreCase("dac3")) ? "audio/ac3" : (attributeValue.equalsIgnoreCase("ec-3") || attributeValue.equalsIgnoreCase("dec3")) ? "audio/eac3" : attributeValue.equalsIgnoreCase("dtsc") ? "audio/vnd.dts" : (attributeValue.equalsIgnoreCase("dtsh") || attributeValue.equalsIgnoreCase("dtsl")) ? "audio/vnd.dts.hd" : attributeValue.equalsIgnoreCase("dtse") ? "audio/vnd.dts.hd;profile=lbr" : attributeValue.equalsIgnoreCase("opus") ? "audio/opus" : null;
        int intValue = ((Integer) m4006c("Type")).intValue();
        if (intValue == 2) {
            ArrayList m19223p = m19223p(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            c4709r.f18479l = AbstractC4668T.m7742q("video/mp4");
            c4709r.f18487t = AbstractC1943o.m4003i(xmlPullParser, "MaxWidth");
            c4709r.f18488u = AbstractC1943o.m4003i(xmlPullParser, "MaxHeight");
            c4709r.f18483p = m19223p;
        } else if (intValue == 1) {
            if (str == null) {
                str = "audio/mp4a-latm";
            }
            int m4003i = AbstractC1943o.m4003i(xmlPullParser, "Channels");
            int m4003i2 = AbstractC1943o.m4003i(xmlPullParser, "SamplingRate");
            ArrayList m19223p2 = m19223p(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            boolean isEmpty = m19223p2.isEmpty();
            ArrayList arrayList = m19223p2;
            if (isEmpty) {
                arrayList = m19223p2;
                if ("audio/mp4a-latm".equals(str)) {
                    arrayList = Collections.singletonList(AbstractC1730b.m3791a(m4003i2, m4003i));
                }
            }
            c4709r.f18479l = AbstractC4668T.m7742q("audio/mp4");
            c4709r.f18458E = m4003i;
            c4709r.f18459F = m4003i2;
            c4709r.f18483p = arrayList;
        } else if (intValue == 3) {
            String str2 = (String) m4006c("Subtype");
            if (str2 != null) {
                if (str2.equals("CAPT")) {
                    i8 = 64;
                } else if (str2.equals("DESC")) {
                    i8 = 1024;
                }
                c4709r.f18479l = AbstractC4668T.m7742q("application/mp4");
                c4709r.f18473f = i8;
            }
            i8 = 0;
            c4709r.f18479l = AbstractC4668T.m7742q("application/mp4");
            c4709r.f18473f = i8;
        } else {
            c4709r.f18479l = AbstractC4668T.m7742q("application/mp4");
        }
        c4709r.f18468a = xmlPullParser.getAttributeValue(null, "Index");
        c4709r.f18469b = (String) m4006c("Name");
        c4709r.f18480m = AbstractC4668T.m7742q(str);
        c4709r.f18475h = AbstractC1943o.m4003i(xmlPullParser, "Bitrate");
        c4709r.f18471d = (String) m4006c("Language");
        this.f50883e = new C4711s(c4709r);
    }
}
