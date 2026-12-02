package p181V1;

import java.nio.ByteBuffer;
import p199X1.AbstractC5617G;

/* renamed from: V1.n */
/* loaded from: classes3.dex */
public final class C4891n extends AbstractC4886i {
    @Override // p181V1.AbstractC4886i
    /* renamed from: a */
    public final C4883f mo8140a(C4883f c4883f) {
        int i8 = c4883f.f19513c;
        if (i8 == 3 || i8 == 2 || i8 == 268435456 || i8 == 21 || i8 == 1342177280 || i8 == 22 || i8 == 1610612736 || i8 == 4) {
            return i8 != 2 ? new C4883f(c4883f.f19511a, c4883f.f19512b, 2) : C4883f.f19510e;
        }
        throw new C4884g(c4883f);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5 A[ADDED_TO_REGION, LOOP:6: B:42:0x00e5->B:43:0x00e7, LOOP_START, PHI: r0
      0x00e5: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:13:0x003e, B:43:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p181V1.InterfaceC4885h
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo8138h(ByteBuffer byteBuffer) {
        int i8;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i9 = limit - position;
        int i10 = this.f19517b.f19513c;
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 21) {
                    if (i10 != 22) {
                        if (i10 != 268435456) {
                            if (i10 != 1342177280) {
                                if (i10 != 1610612736) {
                                    throw new IllegalStateException();
                                }
                            }
                        }
                        ByteBuffer m8144m = m8144m(i9);
                        i8 = this.f19517b.f19513c;
                        if (i8 == 3) {
                            while (position < limit) {
                                m8144m.put((byte) 0);
                                m8144m.put((byte) ((byteBuffer.get(position) & 255) - 128));
                                position++;
                            }
                        } else if (i8 == 4) {
                            while (position < limit) {
                                short m9296h = (short) (AbstractC5617G.m9296h(byteBuffer.getFloat(position), -1.0f, 1.0f) * 32767.0f);
                                m8144m.put((byte) (m9296h & 255));
                                m8144m.put((byte) ((m9296h >> 8) & 255));
                                position += 4;
                            }
                        } else if (i8 == 21) {
                            while (position < limit) {
                                m8144m.put(byteBuffer.get(position + 1));
                                m8144m.put(byteBuffer.get(position + 2));
                                position += 3;
                            }
                        } else if (i8 == 22) {
                            while (position < limit) {
                                m8144m.put(byteBuffer.get(position + 2));
                                m8144m.put(byteBuffer.get(position + 3));
                                position += 4;
                            }
                        } else if (i8 == 268435456) {
                            while (position < limit) {
                                m8144m.put(byteBuffer.get(position + 1));
                                m8144m.put(byteBuffer.get(position));
                                position += 2;
                            }
                        } else if (i8 == 1342177280) {
                            while (position < limit) {
                                m8144m.put(byteBuffer.get(position + 1));
                                m8144m.put(byteBuffer.get(position));
                                position += 3;
                            }
                        } else {
                            if (i8 != 1610612736) {
                                throw new IllegalStateException();
                            }
                            while (position < limit) {
                                m8144m.put(byteBuffer.get(position + 1));
                                m8144m.put(byteBuffer.get(position));
                                position += 4;
                            }
                        }
                        byteBuffer.position(byteBuffer.limit());
                        m8144m.flip();
                    }
                }
                i9 /= 3;
            }
            i9 /= 2;
            ByteBuffer m8144m2 = m8144m(i9);
            i8 = this.f19517b.f19513c;
            if (i8 == 3) {
            }
            byteBuffer.position(byteBuffer.limit());
            m8144m2.flip();
        }
        i9 *= 2;
        ByteBuffer m8144m22 = m8144m(i9);
        i8 = this.f19517b.f19513c;
        if (i8 == 3) {
        }
        byteBuffer.position(byteBuffer.limit());
        m8144m22.flip();
    }
}
