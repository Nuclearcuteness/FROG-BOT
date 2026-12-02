package p297i2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p003A2.C0047P;
import p070I0.AbstractC1558M;
import p172U1.AbstractC4668T;
import p172U1.C4681d;
import p172U1.C4711s;
import p181V1.AbstractC4881d;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p241b7.AbstractC6437i;
import p288h2.AbstractC7551l;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8321U;
import p301i6.AbstractC8323W;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8322V;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: i2.b */
/* loaded from: classes3.dex */
public final class C7752b {

    /* renamed from: c */
    public static final C7752b f31701c = new C7752b(AbstractC8318Q.m13924t(C7751a.f31697d));

    /* renamed from: d */
    public static final C8354n0 f31702d;

    /* renamed from: e */
    public static final AbstractC8321U f31703e;

    /* renamed from: a */
    public final SparseArray f31704a = new SparseArray();

    /* renamed from: b */
    public final int f31705b;

    static {
        Object[] objArr = {2, 5, 6};
        AbstractC8367u.m13977e(objArr);
        f31702d = AbstractC8318Q.m13920n(3, objArr);
        C0047P c0047p = new C0047P(4, 11);
        c0047p.mo96C(5, 6);
        c0047p.mo96C(17, 6);
        c0047p.mo96C(7, 6);
        c0047p.mo96C(30, 10);
        c0047p.mo96C(18, 6);
        c0047p.mo96C(6, 8);
        c0047p.mo96C(8, 8);
        c0047p.mo96C(14, 8);
        f31703e = c0047p.mo106c();
    }

    public C7752b(C8354n0 c8354n0) {
        for (int i8 = 0; i8 < c8354n0.f35982p; i8++) {
            C7751a c7751a = (C7751a) c8354n0.get(i8);
            this.f31704a.put(c7751a.f31698a, c7751a);
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f31704a.size(); i10++) {
            i9 = Math.max(i9, ((C7751a) this.f31704a.valueAt(i10)).f31699b);
        }
        this.f31705b = i9;
    }

    /* renamed from: a */
    public static C8354n0 m13375a(int[] iArr, int i8) {
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i9 = 0;
        if (iArr == null) {
            iArr = new int[0];
        }
        int i10 = 0;
        while (i9 < iArr.length) {
            C7751a c7751a = new C7751a(iArr[i9], i8);
            int i11 = i10 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i11);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i10] = c7751a;
            i9++;
            i10 = i11;
        }
        return AbstractC8318Q.m13920n(i10, objArr);
    }

    /* renamed from: b */
    public static C7752b m13376b(Context context, C4681d c4681d, C5179E c5179e) {
        return m13377c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c4681d, c5179e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0257, code lost:
    
        if (r6.equals("Xiaomi") == false) goto L90;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7752b m13377c(Context context, Intent intent, C4681d c4681d, C5179E c5179e) {
        C5179E c5179e2;
        List audioDevicesForAttributes;
        boolean isDirectPlaybackSupported;
        int type;
        List directProfilesForAttributes;
        int encapsulationType;
        int format;
        int[] channelMasks;
        int[] channelMasks2;
        AudioManager m8115u = AbstractC4881d.m8115u(context);
        int i8 = 0;
        if (c5179e != null) {
            c5179e2 = c5179e;
        } else {
            c5179e2 = null;
            if (Build.VERSION.SDK_INT >= 33) {
                audioDevicesForAttributes = m8115u.getAudioDevicesForAttributes((AudioAttributes) c4681d.m7761b().f18262a);
                if (!audioDevicesForAttributes.isEmpty()) {
                    c5179e2 = new C5179E(14, AbstractC1558M.m3337e(audioDevicesForAttributes.get(0)));
                }
            }
        }
        int i9 = Build.VERSION.SDK_INT;
        AbstractC8321U abstractC8321U = f31703e;
        if (i9 >= 33 && (AbstractC5617G.m9274S(context) || (i9 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            directProfilesForAttributes = m8115u.getDirectProfilesForAttributes((AudioAttributes) c4681d.m7761b().f18262a);
            HashMap hashMap = new HashMap();
            hashMap.put(2, new HashSet(AbstractC6437i.m11048x(12)));
            for (int i10 = 0; i10 < directProfilesForAttributes.size(); i10++) {
                AudioProfile m13124c = AbstractC7551l.m13124c(directProfilesForAttributes.get(i10));
                encapsulationType = m13124c.getEncapsulationType();
                if (encapsulationType != 1) {
                    format = m13124c.getFormat();
                    if (AbstractC5617G.m9270O(format) || abstractC8321U.containsKey(Integer.valueOf(format))) {
                        if (hashMap.containsKey(Integer.valueOf(format))) {
                            Set set = (Set) hashMap.get(Integer.valueOf(format));
                            set.getClass();
                            channelMasks2 = m13124c.getChannelMasks();
                            set.addAll(AbstractC6437i.m11048x(channelMasks2));
                        } else {
                            Integer valueOf = Integer.valueOf(format);
                            channelMasks = m13124c.getChannelMasks();
                            hashMap.put(valueOf, new HashSet(AbstractC6437i.m11048x(channelMasks)));
                        }
                    }
                }
            }
            C8316O c8316o = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            for (Map.Entry entry : hashMap.entrySet()) {
                C7751a c7751a = new C7751a(((Integer) entry.getKey()).intValue(), (Set) entry.getValue());
                int i11 = i8 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i11);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i8] = c7751a;
                i8 = i11;
            }
            return new C7752b(AbstractC8318Q.m13920n(i8, objArr));
        }
        if (i9 >= 23) {
            AudioDeviceInfo[] devices = c5179e2 == null ? m8115u.getDevices(2) : new AudioDeviceInfo[]{(AudioDeviceInfo) c5179e2.f20878n};
            C8322V c8322v = new C8322V(4);
            c8322v.m13905b(8, 7);
            if (i9 >= 31) {
                c8322v.m13905b(26, 27);
            }
            if (i9 >= 33) {
                c8322v.m13904a(30);
            }
            AbstractC8323W m13939i = c8322v.m13939i();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                type = audioDeviceInfo.getType();
                if (m13939i.contains(Integer.valueOf(type))) {
                    return f31701c;
                }
            }
        }
        C8322V c8322v2 = new C8322V(4);
        c8322v2.m13904a(2);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 29 && (AbstractC5617G.m9274S(context) || (i12 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            C8316O c8316o2 = AbstractC8318Q.f35904n;
            C8315N c8315n = new C8315N(4);
            AbstractC8303B0 it = abstractC8321U.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                if (Build.VERSION.SDK_INT >= AbstractC5617G.m9312r(intValue)) {
                    isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), (AudioAttributes) c4681d.m7761b().f18262a);
                    if (isDirectPlaybackSupported) {
                        c8315n.m13904a(num);
                    }
                }
            }
            c8315n.m13904a(2);
            C8354n0 m13918i = c8315n.m13918i();
            m13918i.getClass();
            c8322v2.m13908e(m13918i);
            return new C7752b(m13375a(AbstractC6437i.m11026P(c8322v2.m13939i()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z8 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z8) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            C8354n0 c8354n0 = f31702d;
            c8354n0.getClass();
            c8322v2.m13908e(c8354n0);
        }
        if (intent == null || z8 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C7752b(m13375a(AbstractC6437i.m11026P(c8322v2.m13939i()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List m11048x = AbstractC6437i.m11048x(intArrayExtra);
            m11048x.getClass();
            c8322v2.m13908e(m11048x);
        }
        return new C7752b(m13375a(AbstractC6437i.m11026P(c8322v2.m13939i()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ff, code lost:
    
        if (r15 != 5) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair m13378d(C4711s c4711s, C4681d c4681d) {
        boolean isDirectPlaybackSupported;
        int m9314t;
        String str = c4711s.f18564n;
        str.getClass();
        int m7729d = AbstractC4668T.m7729d(str, c4711s.f18561k);
        Integer valueOf = Integer.valueOf(m7729d);
        AbstractC8321U abstractC8321U = f31703e;
        if (!abstractC8321U.containsKey(valueOf)) {
            return null;
        }
        SparseArray sparseArray = this.f31704a;
        int i8 = 6;
        if (m7729d == 18 && !AbstractC5617G.m9302k(sparseArray, 18)) {
            m7729d = 6;
        } else if ((m7729d == 8 && !AbstractC5617G.m9302k(sparseArray, 8)) || (m7729d == 30 && !AbstractC5617G.m9302k(sparseArray, 30))) {
            m7729d = 7;
        }
        if (!AbstractC5617G.m9302k(sparseArray, m7729d)) {
            return null;
        }
        C7751a c7751a = (C7751a) sparseArray.get(m7729d);
        c7751a.getClass();
        int i9 = 0;
        r11 = false;
        boolean contains = false;
        int i10 = 10;
        int i11 = c7751a.f31699b;
        AbstractC8323W abstractC8323W = c7751a.f31700c;
        int i12 = c4711s.f18540F;
        if (i12 == -1 || m7729d == 18) {
            int i13 = c4711s.f18541G;
            if (i13 == -1) {
                i13 = 48000;
            }
            if (abstractC8323W != null) {
                i9 = i11;
            } else {
                int i14 = Build.VERSION.SDK_INT;
                int i15 = c7751a.f31698a;
                if (i14 >= 29) {
                    while (true) {
                        if (i10 <= 0) {
                            break;
                        }
                        int m9314t2 = AbstractC5617G.m9314t(i10);
                        if (m9314t2 != 0) {
                            isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i15).setSampleRate(i13).setChannelMask(m9314t2).build(), (AudioAttributes) c4681d.m7761b().f18262a);
                            if (isDirectPlaybackSupported) {
                                i9 = i10;
                                break;
                            }
                        }
                        i10--;
                    }
                } else {
                    Object obj = abstractC8321U.get(Integer.valueOf(i15));
                    i9 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
            i12 = i9;
        } else if (!c4711s.f18564n.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (abstractC8323W != null) {
                int m9314t3 = AbstractC5617G.m9314t(i12);
                if (m9314t3 != 0) {
                    contains = abstractC8323W.contains(Integer.valueOf(m9314t3));
                }
            } else if (i12 <= i11) {
                contains = true;
            }
            if (!contains) {
                return null;
            }
        } else if (i12 > 10) {
            return null;
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 <= 28) {
            if (i12 == 7) {
                i8 = 8;
            } else if (i12 != 3) {
                if (i12 != 4) {
                }
            }
            if (i16 <= 26 && "fugu".equals(Build.DEVICE) && i8 == 1) {
                i8 = 2;
            }
            m9314t = AbstractC5617G.m9314t(i8);
            if (m9314t != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(m7729d), Integer.valueOf(m9314t));
        }
        i8 = i12;
        if (i16 <= 26) {
            i8 = 2;
        }
        m9314t = AbstractC5617G.m9314t(i8);
        if (m9314t != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r3 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean contentEquals;
        if (this != obj) {
            if (obj instanceof C7752b) {
                C7752b c7752b = (C7752b) obj;
                SparseArray sparseArray = this.f31704a;
                SparseArray sparseArray2 = c7752b.f31704a;
                String str = AbstractC5617G.f22445a;
                if (sparseArray != null) {
                    if (sparseArray2 != null) {
                        if (Build.VERSION.SDK_INT >= 31) {
                            contentEquals = sparseArray.contentEquals(sparseArray2);
                        } else {
                            int size = sparseArray.size();
                            if (size == sparseArray2.size()) {
                                for (int i8 = 0; i8 < size; i8++) {
                                    if (Objects.equals(sparseArray.valueAt(i8), sparseArray2.get(sparseArray.keyAt(i8)))) {
                                    }
                                }
                                contentEquals = true;
                            }
                        }
                    }
                    contentEquals = false;
                    break;
                }
                if (!contentEquals || this.f31705b != c7752b.f31705b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i8;
        SparseArray sparseArray = this.f31704a;
        String str = AbstractC5617G.f22445a;
        if (Build.VERSION.SDK_INT >= 31) {
            i8 = sparseArray.contentHashCode();
        } else {
            int i9 = 17;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                i9 = Objects.hashCode(sparseArray.valueAt(i10)) + ((sparseArray.keyAt(i10) + (i9 * 31)) * 31);
            }
            i8 = i9;
        }
        return (i8 * 31) + this.f31705b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f31705b + ", audioProfiles=" + this.f31704a + "]";
    }
}
