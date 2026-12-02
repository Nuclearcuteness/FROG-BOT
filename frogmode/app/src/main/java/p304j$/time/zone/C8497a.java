package p304j$.time.zone;

import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.TimeZone;
import p304j$.time.ZoneOffset;

/* renamed from: j$.time.zone.a */
/* loaded from: classes2.dex */
public final class C8497a implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;

    /* renamed from: a */
    public byte f36353a;

    /* renamed from: b */
    public Serializable f36354b;

    public C8497a() {
    }

    public C8497a(byte b8, Serializable serializable) {
        this.f36353a = b8;
        this.f36354b = serializable;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b8 = this.f36353a;
        Serializable serializable = this.f36354b;
        objectOutput.writeByte(b8);
        if (b8 != 1) {
            if (b8 == 2) {
                C8498b c8498b = (C8498b) serializable;
                m14383c(c8498b.f36355a, objectOutput);
                m14384d(c8498b.f36357c, objectOutput);
                m14384d(c8498b.f36358d, objectOutput);
                return;
            }
            if (b8 == 3) {
                ((C8501e) serializable).writeExternal(objectOutput);
                return;
            } else {
                if (b8 != 100) {
                    throw new InvalidClassException("Unknown serialized type");
                }
                objectOutput.writeUTF(((C8502f) serializable).f36380g.getID());
                return;
            }
        }
        C8502f c8502f = (C8502f) serializable;
        long[] jArr = c8502f.f36374a;
        objectOutput.writeInt(jArr.length);
        for (long j8 : jArr) {
            m14383c(j8, objectOutput);
        }
        for (ZoneOffset zoneOffset : c8502f.f36375b) {
            m14384d(zoneOffset, objectOutput);
        }
        long[] jArr2 = c8502f.f36376c;
        objectOutput.writeInt(jArr2.length);
        for (long j9 : jArr2) {
            m14383c(j9, objectOutput);
        }
        for (ZoneOffset zoneOffset2 : c8502f.f36378e) {
            m14384d(zoneOffset2, objectOutput);
        }
        C8501e[] c8501eArr = c8502f.f36379f;
        objectOutput.writeByte(c8501eArr.length);
        for (C8501e c8501e : c8501eArr) {
            c8501e.writeExternal(objectOutput);
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        Serializable c8502f;
        byte readByte = objectInput.readByte();
        this.f36353a = readByte;
        if (readByte == 1) {
            int readInt = objectInput.readInt();
            long[] jArr = C8502f.f36370i;
            long[] jArr2 = readInt == 0 ? jArr : new long[readInt];
            for (int i8 = 0; i8 < readInt; i8++) {
                jArr2[i8] = m14381a(objectInput);
            }
            int i9 = readInt + 1;
            ZoneOffset[] zoneOffsetArr = new ZoneOffset[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                zoneOffsetArr[i10] = m14382b(objectInput);
            }
            int readInt2 = objectInput.readInt();
            if (readInt2 != 0) {
                jArr = new long[readInt2];
            }
            long[] jArr3 = jArr;
            for (int i11 = 0; i11 < readInt2; i11++) {
                jArr3[i11] = m14381a(objectInput);
            }
            int i12 = readInt2 + 1;
            ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                zoneOffsetArr2[i13] = m14382b(objectInput);
            }
            int readByte2 = objectInput.readByte();
            C8501e[] c8501eArr = readByte2 == 0 ? C8502f.f36371j : new C8501e[readByte2];
            for (int i14 = 0; i14 < readByte2; i14++) {
                c8501eArr[i14] = C8501e.m14386a(objectInput);
            }
            c8502f = new C8502f(jArr2, zoneOffsetArr, jArr3, zoneOffsetArr2, c8501eArr);
        } else if (readByte == 2) {
            long m14381a = m14381a(objectInput);
            ZoneOffset m14382b = m14382b(objectInput);
            ZoneOffset m14382b2 = m14382b(objectInput);
            if (m14382b.equals(m14382b2)) {
                throw new IllegalArgumentException("Offsets must not be equal");
            }
            c8502f = new C8498b(m14381a, m14382b, m14382b2);
        } else if (readByte == 3) {
            c8502f = C8501e.m14386a(objectInput);
        } else {
            if (readByte != 100) {
                throw new StreamCorruptedException("Unknown serialized type");
            }
            c8502f = new C8502f(TimeZone.getTimeZone(objectInput.readUTF()));
        }
        this.f36354b = c8502f;
    }

    private Object readResolve() {
        return this.f36354b;
    }

    /* renamed from: b */
    public static ZoneOffset m14382b(ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        return readByte == Byte.MAX_VALUE ? ZoneOffset.m14185b0(objectInput.readInt()) : ZoneOffset.m14185b0(readByte * 900);
    }

    /* renamed from: c */
    public static void m14383c(long j8, ObjectOutput objectOutput) {
        if (j8 >= -4575744000L && j8 < 10413792000L && j8 % 900 == 0) {
            int i8 = (int) ((j8 + 4575744000L) / 900);
            objectOutput.writeByte((i8 >>> 16) & 255);
            objectOutput.writeByte((i8 >>> 8) & 255);
            objectOutput.writeByte(i8 & 255);
            return;
        }
        objectOutput.writeByte(255);
        objectOutput.writeLong(j8);
    }

    /* renamed from: a */
    public static long m14381a(ObjectInput objectInput) {
        if ((objectInput.readByte() & 255) == 255) {
            return objectInput.readLong();
        }
        return ((((r0 << 16) + ((objectInput.readByte() & 255) << 8)) + (objectInput.readByte() & 255)) * 900) - 4575744000L;
    }

    /* renamed from: d */
    public static void m14384d(ZoneOffset zoneOffset, ObjectOutput objectOutput) {
        int i8 = zoneOffset.f36090b;
        int i9 = i8 % 900 == 0 ? i8 / 900 : 127;
        objectOutput.writeByte(i9);
        if (i9 == 127) {
            objectOutput.writeInt(i8);
        }
    }
}
