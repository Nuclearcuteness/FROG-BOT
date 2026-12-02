package p182V2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p148R2.C3752a;
import p172U1.C4667S;
import p181V1.AbstractC4881d;

/* renamed from: V2.a */
/* loaded from: classes3.dex */
public final class C4892a extends AbstractC4881d {

    /* renamed from: n */
    public static final Pattern f19569n = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: l */
    public final CharsetDecoder f19570l = StandardCharsets.UTF_8.newDecoder();

    /* renamed from: m */
    public final CharsetDecoder f19571m = StandardCharsets.ISO_8859_1.newDecoder();

    @Override // p181V1.AbstractC4881d
    /* renamed from: n */
    public final C4667S mo7211n(C3752a c3752a, ByteBuffer byteBuffer) {
        String str;
        CharsetDecoder charsetDecoder = this.f19571m;
        CharsetDecoder charsetDecoder2 = this.f19570l;
        String str2 = null;
        try {
            str = charsetDecoder2.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String charBuffer = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                str = charBuffer;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                str = null;
            } catch (Throwable th) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            charsetDecoder2.reset();
            byteBuffer.rewind();
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (str == null) {
            return new C4667S(new C4894c(bArr, null, null));
        }
        Matcher matcher = f19569n.matcher(str);
        String str3 = null;
        for (int i8 = 0; matcher.find(i8); i8 = matcher.end()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group != null) {
                String m11801z = AbstractC6581D.m11801z(group);
                m11801z.getClass();
                if (m11801z.equals("streamurl")) {
                    str3 = group2;
                } else if (m11801z.equals("streamtitle")) {
                    str2 = group2;
                }
            }
        }
        return new C4667S(new C4894c(bArr, str2, str3));
    }
}
