package p003A2;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.regex.Matcher;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p301i6.AbstractC8318Q;
import p402u2.AbstractC11253y;
import p402u2.C11252x;

/* renamed from: A2.l0 */
/* loaded from: classes3.dex */
public final class C0080l0 {

    /* renamed from: a */
    public int f283a;

    /* renamed from: b */
    public long f284b;

    /* renamed from: c */
    public Object f285c;

    public C0080l0(int i8, URL url, long j8) {
        this.f283a = i8;
        this.f285c = url;
        this.f284b = j8;
    }

    /* renamed from: b */
    public static byte[] m281b(byte b8, DataInputStream dataInputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = {b8, dataInputStream.readByte()};
        byteArrayOutputStream.write(bArr);
        while (true) {
            if (bArr[0] == 13 && bArr[1] == 10) {
                return byteArrayOutputStream.toByteArray();
            }
            bArr[0] = bArr[1];
            byte readByte = dataInputStream.readByte();
            bArr[1] = readByte;
            byteArrayOutputStream.write(readByte);
        }
    }

    /* renamed from: a */
    public AbstractC8318Q m282a(byte[] bArr) {
        long j8;
        AbstractC3489c.m6489z(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
        String str = new String(bArr, 0, bArr.length - 2, C11252x.f47858s);
        ArrayList arrayList = (ArrayList) this.f285c;
        arrayList.add(str);
        int i8 = this.f283a;
        if (i8 == 1) {
            if (!AbstractC11253y.f47865a.matcher(str).matches() && !AbstractC11253y.f47866b.matcher(str).matches()) {
                return null;
            }
            this.f283a = 2;
            return null;
        }
        if (i8 != 2) {
            throw new IllegalStateException();
        }
        try {
            Matcher matcher = AbstractC11253y.f47867c.matcher(str);
            if (matcher.find()) {
                String group = matcher.group(1);
                group.getClass();
                j8 = Long.parseLong(group);
            } else {
                j8 = -1;
            }
            if (j8 != -1) {
                this.f284b = j8;
            }
            if (!str.isEmpty()) {
                return null;
            }
            if (this.f284b > 0) {
                this.f283a = 3;
                return null;
            }
            AbstractC8318Q m13922p = AbstractC8318Q.m13922p(arrayList);
            arrayList.clear();
            this.f283a = 1;
            this.f284b = 0L;
            return m13922p;
        } catch (NumberFormatException e3) {
            throw C4670V.m7744b(str, e3);
        }
    }
}
