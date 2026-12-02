package p297i2;

import java.nio.ByteBuffer;
import p181V1.AbstractC4886i;
import p181V1.C4883f;
import p181V1.C4884g;

/* renamed from: i2.E */
/* loaded from: classes3.dex */
public final class C7749E extends AbstractC4886i {

    /* renamed from: i */
    public static final int f31689i = Float.floatToIntBits(Float.NaN);

    /* renamed from: n */
    public static void m13374n(int i8, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i8 * 4.656612875245797E-10d));
        if (floatToIntBits == f31689i) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // p181V1.AbstractC4886i
    /* renamed from: a */
    public final C4883f mo8140a(C4883f c4883f) {
        int i8 = c4883f.f19513c;
        if (i8 == 21 || i8 == 1342177280 || i8 == 22 || i8 == 1610612736 || i8 == 4) {
            return i8 != 4 ? new C4883f(c4883f.f19511a, c4883f.f19512b, 4) : C4883f.f19510e;
        }
        throw new C4884g(c4883f);
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: h */
    public final void mo8138h(ByteBuffer byteBuffer) {
        ByteBuffer m8144m;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i8 = limit - position;
        int i9 = this.f19517b.f19513c;
        if (i9 == 21) {
            m8144m = m8144m((i8 / 3) * 4);
            while (position < limit) {
                m13374n(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), m8144m);
                position += 3;
            }
        } else if (i9 == 22) {
            m8144m = m8144m(i8);
            while (position < limit) {
                m13374n((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), m8144m);
                position += 4;
            }
        } else if (i9 == 1342177280) {
            m8144m = m8144m((i8 / 3) * 4);
            while (position < limit) {
                m13374n(((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), m8144m);
                position += 3;
            }
        } else {
            if (i9 != 1610612736) {
                throw new IllegalStateException();
            }
            m8144m = m8144m(i8);
            while (position < limit) {
                m13374n((byteBuffer.get(position + 3) & 255) | ((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), m8144m);
                position += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        m8144m.flip();
    }
}
