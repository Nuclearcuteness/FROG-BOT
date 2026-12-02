package p304j$.time.chrono;

import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.LocalDate;
import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.EnumC8476a;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.chrono.D */
/* loaded from: classes2.dex */
public final class C8393D implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* renamed from: a */
    public byte f36100a;

    /* renamed from: b */
    public Object f36101b;

    public C8393D() {
    }

    public C8393D(byte b8, Object obj) {
        this.f36100a = b8;
        this.f36101b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b8 = this.f36100a;
        Object obj = this.f36101b;
        objectOutput.writeByte(b8);
        switch (b8) {
            case 1:
                objectOutput.writeUTF(((AbstractC8399a) obj).mo14221n());
                return;
            case 2:
                C8404f c8404f = (C8404f) obj;
                objectOutput.writeObject(c8404f.f36112a);
                objectOutput.writeObject(c8404f.f36113b);
                return;
            case 3:
                C8408j c8408j = (C8408j) obj;
                objectOutput.writeObject(c8408j.f36121a);
                objectOutput.writeObject(c8408j.f36122b);
                objectOutput.writeObject(c8408j.f36123c);
                return;
            case 4:
                C8421w c8421w = (C8421w) obj;
                c8421w.getClass();
                objectOutput.writeInt(AbstractC8491p.m14361a(c8421w, EnumC8476a.YEAR));
                objectOutput.writeByte(AbstractC8491p.m14361a(c8421w, EnumC8476a.MONTH_OF_YEAR));
                objectOutput.writeByte(AbstractC8491p.m14361a(c8421w, EnumC8476a.DAY_OF_MONTH));
                return;
            case 5:
                objectOutput.writeByte(((C8422x) obj).f36154a);
                return;
            case 6:
                C8414p c8414p = (C8414p) obj;
                objectOutput.writeObject(c8414p.f36136a);
                objectOutput.writeInt(AbstractC8491p.m14361a(c8414p, EnumC8476a.YEAR));
                objectOutput.writeByte(AbstractC8491p.m14361a(c8414p, EnumC8476a.MONTH_OF_YEAR));
                objectOutput.writeByte(AbstractC8491p.m14361a(c8414p, EnumC8476a.DAY_OF_MONTH));
                return;
            case 7:
                C8391B c8391b = (C8391B) obj;
                c8391b.getClass();
                objectOutput.writeInt(AbstractC8491p.m14361a(c8391b, EnumC8476a.YEAR));
                objectOutput.writeByte(AbstractC8491p.m14361a(c8391b, EnumC8476a.MONTH_OF_YEAR));
                objectOutput.writeByte(AbstractC8491p.m14361a(c8391b, EnumC8476a.DAY_OF_MONTH));
                return;
            case 8:
                C8397H c8397h = (C8397H) obj;
                c8397h.getClass();
                objectOutput.writeInt(AbstractC8491p.m14361a(c8397h, EnumC8476a.YEAR));
                objectOutput.writeByte(AbstractC8491p.m14361a(c8397h, EnumC8476a.MONTH_OF_YEAR));
                objectOutput.writeByte(AbstractC8491p.m14361a(c8397h, EnumC8476a.DAY_OF_MONTH));
                return;
            case 9:
                C8405g c8405g = (C8405g) obj;
                objectOutput.writeUTF(c8405g.f36115a.mo14221n());
                objectOutput.writeInt(c8405g.f36116b);
                objectOutput.writeInt(c8405g.f36117c);
                objectOutput.writeInt(c8405g.f36118d);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        Object m14038X;
        byte readByte = objectInput.readByte();
        this.f36100a = readByte;
        switch (readByte) {
            case 1:
                ConcurrentHashMap concurrentHashMap = AbstractC8399a.f36108a;
                m14038X = AbstractC8385a.m14038X(objectInput.readUTF());
                break;
            case 2:
                m14038X = ((ChronoLocalDate) objectInput.readObject()).mo14121z((LocalTime) objectInput.readObject());
                break;
            case 3:
                m14038X = ((InterfaceC8402d) objectInput.readObject()).mo14138p((ZoneOffset) objectInput.readObject()).mo14202k((ZoneId) objectInput.readObject());
                break;
            case 4:
                LocalDate localDate = C8421w.f36148d;
                int readInt = objectInput.readInt();
                byte readByte2 = objectInput.readByte();
                byte readByte3 = objectInput.readByte();
                C8419u.f36146c.getClass();
                m14038X = new C8421w(LocalDate.m14100of(readInt, readByte2, readByte3));
                break;
            case 5:
                C8422x c8422x = C8422x.f36152d;
                m14038X = C8422x.m14266n(objectInput.readByte());
                break;
            case 6:
                C8412n c8412n = (C8412n) objectInput.readObject();
                int readInt2 = objectInput.readInt();
                byte readByte4 = objectInput.readByte();
                byte readByte5 = objectInput.readByte();
                c8412n.getClass();
                m14038X = new C8414p(c8412n, readInt2, readByte4, readByte5);
                break;
            case 7:
                int readInt3 = objectInput.readInt();
                byte readByte6 = objectInput.readByte();
                byte readByte7 = objectInput.readByte();
                C8424z.f36158c.getClass();
                m14038X = new C8391B(LocalDate.m14100of(readInt3 + 1911, readByte6, readByte7));
                break;
            case 8:
                int readInt4 = objectInput.readInt();
                byte readByte8 = objectInput.readByte();
                byte readByte9 = objectInput.readByte();
                C8395F.f36103c.getClass();
                m14038X = new C8397H(LocalDate.m14100of(readInt4 - 543, readByte8, readByte9));
                break;
            case 9:
                int i8 = C8405g.f36114e;
                m14038X = new C8405g(AbstractC8385a.m14038X(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.f36101b = m14038X;
    }

    private Object readResolve() {
        return this.f36101b;
    }
}
