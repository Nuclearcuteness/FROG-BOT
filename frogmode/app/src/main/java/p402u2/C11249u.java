package p402u2;

import android.os.Handler;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import p003A2.C0080l0;
import p037E2.InterfaceC0730l;
import p129P.AbstractC3489c;
import p241b7.AbstractC6437i;
import p301i6.AbstractC8318Q;
import p317k2.C8991t;
import p396t3.RunnableC11039R0;

/* renamed from: u2.u */
/* loaded from: classes3.dex */
public final class C11249u implements InterfaceC0730l {

    /* renamed from: m */
    public final DataInputStream f47848m;

    /* renamed from: n */
    public final C0080l0 f47849n;

    /* renamed from: o */
    public volatile boolean f47850o;

    /* renamed from: p */
    public final /* synthetic */ C11252x f47851p;

    public C11249u(C11252x c11252x, InputStream inputStream) {
        this.f47851p = c11252x;
        this.f47848m = new DataInputStream(inputStream);
        C0080l0 c0080l0 = new C0080l0();
        c0080l0.f285c = new ArrayList();
        c0080l0.f283a = 1;
        this.f47849n = c0080l0;
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public final void mo175d() {
        String str;
        while (!this.f47850o) {
            byte readByte = this.f47848m.readByte();
            if (readByte == 36) {
                int readUnsignedByte = this.f47848m.readUnsignedByte();
                int readUnsignedShort = this.f47848m.readUnsignedShort();
                byte[] bArr = new byte[readUnsignedShort];
                this.f47848m.readFully(bArr, 0, readUnsignedShort);
                C11227F c11227f = (C11227F) this.f47851p.f47861o.get(Integer.valueOf(readUnsignedByte));
                if (c11227f != null && !this.f47851p.f47864r) {
                    c11227f.f47705q.add(bArr);
                }
            } else if (this.f47851p.f47864r) {
                continue;
            } else {
                C8991t c8991t = this.f47851p.f47859m;
                C0080l0 c0080l0 = this.f47849n;
                DataInputStream dataInputStream = this.f47848m;
                c0080l0.getClass();
                AbstractC8318Q m282a = c0080l0.m282a(C0080l0.m281b(readByte, dataInputStream));
                while (m282a == null) {
                    if (c0080l0.f283a == 3) {
                        long j8 = c0080l0.f284b;
                        if (j8 <= 0) {
                            throw new IllegalStateException("Expects a greater than zero Content-Length.");
                        }
                        int m11050z = AbstractC6437i.m11050z(j8);
                        AbstractC3489c.m6426F(m11050z != -1);
                        byte[] bArr2 = new byte[m11050z];
                        dataInputStream.readFully(bArr2, 0, m11050z);
                        AbstractC3489c.m6426F(c0080l0.f283a == 3);
                        if (m11050z > 0) {
                            int i8 = m11050z - 1;
                            if (bArr2[i8] == 10) {
                                if (m11050z > 1) {
                                    int i9 = m11050z - 2;
                                    if (bArr2[i9] == 13) {
                                        str = new String(bArr2, 0, i9, C11252x.f47858s);
                                        ArrayList arrayList = (ArrayList) c0080l0.f285c;
                                        arrayList.add(str);
                                        m282a = AbstractC8318Q.m13922p(arrayList);
                                        ((ArrayList) c0080l0.f285c).clear();
                                        c0080l0.f283a = 1;
                                        c0080l0.f284b = 0L;
                                    }
                                }
                                str = new String(bArr2, 0, i8, C11252x.f47858s);
                                ArrayList arrayList2 = (ArrayList) c0080l0.f285c;
                                arrayList2.add(str);
                                m282a = AbstractC8318Q.m13922p(arrayList2);
                                ((ArrayList) c0080l0.f285c).clear();
                                c0080l0.f283a = 1;
                                c0080l0.f284b = 0L;
                            }
                        }
                        throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
                    }
                    m282a = c0080l0.m282a(C0080l0.m281b(dataInputStream.readByte(), dataInputStream));
                }
                ((Handler) c8991t.f37638n).post(new RunnableC11039R0(c8991t, 2, m282a));
            }
        }
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public final void mo176k() {
        this.f47850o = true;
    }
}
