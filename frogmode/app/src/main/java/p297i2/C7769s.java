package p297i2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import p129P.AbstractC3489c;
import p181V1.AbstractC4886i;
import p181V1.C4883f;
import p181V1.C4884g;
import p199X1.AbstractC5617G;

/* renamed from: i2.s */
/* loaded from: classes3.dex */
public final class C7769s extends AbstractC4886i {

    /* renamed from: i */
    public int[] f31789i;

    /* renamed from: j */
    public int[] f31790j;

    @Override // p181V1.AbstractC4886i
    /* renamed from: a */
    public final C4883f mo8140a(C4883f c4883f) {
        int[] iArr = this.f31789i;
        if (iArr == null) {
            return C4883f.f19510e;
        }
        int i8 = c4883f.f19513c;
        if (!AbstractC5617G.m9270O(i8)) {
            throw new C4884g(c4883f);
        }
        int length = iArr.length;
        int i9 = c4883f.f19512b;
        boolean z8 = i9 != length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= i9) {
                throw new C4884g("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", c4883f);
            }
            z8 |= i11 != i10;
            i10++;
        }
        if (z8) {
            return new C4883f(c4883f.f19511a, iArr.length, i8);
        }
        return C4883f.f19510e;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: h */
    public final void mo8138h(ByteBuffer byteBuffer) {
        int[] iArr = this.f31790j;
        iArr.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer m8144m = m8144m(((limit - position) / this.f19517b.f19514d) * this.f19518c.f19514d);
        while (position < limit) {
            for (int i8 : iArr) {
                int m9316v = (AbstractC5617G.m9316v(this.f19517b.f19513c) * i8) + position;
                int i9 = this.f19517b.f19513c;
                if (i9 != 2) {
                    if (i9 == 3) {
                        m8144m.put(byteBuffer.get(m9316v));
                    } else if (i9 != 4) {
                        if (i9 != 21) {
                            if (i9 != 22) {
                                if (i9 != 268435456) {
                                    if (i9 != 1342177280) {
                                        if (i9 != 1610612736) {
                                            throw new IllegalStateException("Unexpected encoding: " + this.f19517b.f19513c);
                                        }
                                    }
                                }
                            }
                            m8144m.putInt(byteBuffer.getInt(m9316v));
                        }
                        ByteOrder order = byteBuffer.order();
                        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                        byte b8 = byteBuffer.get(order == byteOrder ? m9316v : m9316v + 2);
                        byte b9 = byteBuffer.get(m9316v + 1);
                        if (byteBuffer.order() == byteOrder) {
                            m9316v += 2;
                        }
                        int i10 = ((((b8 << 24) & (-16777216)) | ((b9 << 16) & 16711680)) | ((byteBuffer.get(m9316v) << 8) & 65280)) >> 8;
                        AbstractC3489c.m6488y("Value out of range of 24-bit integer: " + Integer.toHexString(i10), (i10 & (-16777216)) == 0 || (i10 & (-8388608)) == -8388608);
                        AbstractC3489c.m6489z(m8144m.remaining() >= 3);
                        m8144m.put((byte) (m8144m.order() == byteOrder ? (i10 & 16711680) >> 16 : i10 & 255)).put((byte) ((i10 & 65280) >> 8)).put((byte) (m8144m.order() == byteOrder ? i10 & 255 : (i10 & 16711680) >> 16));
                    } else {
                        m8144m.putFloat(byteBuffer.getFloat(m9316v));
                    }
                }
                m8144m.putShort(byteBuffer.getShort(m9316v));
            }
            position += this.f19517b.f19514d;
        }
        byteBuffer.position(limit);
        m8144m.flip();
    }

    @Override // p181V1.AbstractC4886i
    /* renamed from: j */
    public final void mo8141j() {
        this.f31790j = this.f31789i;
    }

    @Override // p181V1.AbstractC4886i
    /* renamed from: l */
    public final void mo8143l() {
        this.f31790j = null;
        this.f31789i = null;
    }
}
