package p431x7;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import p008B.AbstractC0203L;
import p050F6.C1144m;
import p195W6.AbstractC5444k;

/* renamed from: x7.j */
/* loaded from: classes3.dex */
public final class C11921j {

    /* renamed from: a */
    public final InputStream f50377a;

    /* renamed from: b */
    public final CharsetDecoder f50378b;

    /* renamed from: c */
    public final ByteBuffer f50379c;

    /* renamed from: d */
    public boolean f50380d;

    /* renamed from: e */
    public char f50381e;

    public C11921j(InputStream inputStream, Charset charset) {
        byte[] bArr;
        AbstractC5444k.m9028h(inputStream, "inputStream");
        AbstractC5444k.m9028h(charset, "charset");
        this.f50377a = inputStream;
        CharsetDecoder newDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.f50378b = newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        C11918g c11918g = C11918g.f50373o;
        synchronized (c11918g) {
            C1144m c1144m = (C1144m) c11918g.f11719n;
            byte[] bArr2 = (byte[]) (c1144m.isEmpty() ? null : c1144m.removeLast());
            bArr = bArr2 != null ? bArr2 : null;
        }
        ByteBuffer wrap = ByteBuffer.wrap(bArr == null ? new byte[8196] : bArr);
        this.f50379c = wrap;
        wrap.flip();
    }

    /* renamed from: a */
    public final int m19135a(char[] cArr, int i8, int i9) {
        int i10;
        CharsetDecoder charsetDecoder;
        char c6;
        if (i9 == 0) {
            return 0;
        }
        if (i8 < 0 || i8 >= cArr.length || i9 < 0 || i8 + i9 > cArr.length) {
            StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "Unexpected arguments: ", ", ", ", ");
            m517r.append(cArr.length);
            throw new IllegalArgumentException(m517r.toString().toString());
        }
        boolean z8 = true;
        if (this.f50380d) {
            cArr[i8] = this.f50381e;
            i8++;
            i9--;
            this.f50380d = false;
            if (i9 == 0) {
                return 1;
            }
            i10 = 1;
        } else {
            i10 = 0;
        }
        if (i9 == 1) {
            if (this.f50380d) {
                this.f50380d = false;
                c6 = this.f50381e;
            } else {
                char[] cArr2 = new char[2];
                int m19135a = m19135a(cArr2, 0, 2);
                if (m19135a == -1) {
                    c6 = 65535;
                } else if (m19135a == 1) {
                    c6 = cArr2[0];
                } else {
                    if (m19135a != 2) {
                        throw new IllegalStateException(("Unreachable state: " + m19135a).toString());
                    }
                    this.f50381e = cArr2[1];
                    this.f50380d = true;
                    c6 = cArr2[0];
                }
            }
            if (c6 != 65535) {
                cArr[i8] = c6;
                return i10 + 1;
            }
            if (i10 == 0) {
                return -1;
            }
            return i10;
        }
        CharBuffer wrap = CharBuffer.wrap(cArr, i8, i9);
        if (wrap.position() != 0) {
            wrap = wrap.slice();
        }
        CharBuffer charBuffer = wrap;
        boolean z9 = false;
        while (true) {
            charsetDecoder = this.f50378b;
            ByteBuffer byteBuffer = this.f50379c;
            CoderResult decode = charsetDecoder.decode(byteBuffer, charBuffer, z9);
            if (decode.isUnderflow()) {
                if (z9 || !charBuffer.hasRemaining()) {
                    break;
                }
                byteBuffer.compact();
                try {
                    int limit = byteBuffer.limit();
                    int position = byteBuffer.position();
                    int read = this.f50377a.read(byteBuffer.array(), byteBuffer.arrayOffset() + position, position <= limit ? limit - position : 0);
                    if (read >= 0) {
                        byteBuffer.position(position + read);
                        byteBuffer.flip();
                        read = byteBuffer.remaining();
                    }
                    if (read < 0) {
                        if (charBuffer.position() == 0 && !byteBuffer.hasRemaining()) {
                            break;
                        }
                        charsetDecoder.reset();
                        z9 = true;
                    } else {
                        continue;
                    }
                } finally {
                    byteBuffer.flip();
                }
            } else {
                if (decode.isOverflow()) {
                    charBuffer.position();
                    break;
                }
                decode.throwException();
            }
        }
        z8 = z9;
        if (z8) {
            charsetDecoder.reset();
        }
        return (charBuffer.position() != 0 ? charBuffer.position() : -1) + i10;
    }
}
