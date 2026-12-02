package p300i5;

import androidx.lifecycle.AbstractC6195S;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.Media;
import com.anilili.data.model.ProviderData;
import com.anilili.data.model.SourceVariant;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p133P4.C3529t;
import p133P4.C3530u;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;
import p322k7.InterfaceC9495S;
import p333m0.AbstractC10102f;
import p437y4.AbstractC12248u1;
import p437y4.C12193c0;
import p437y4.C12221l1;
import p437y4.C12263z1;
import p437y4.EnumC12257x1;
import p442z0.AbstractC12295c;

/* renamed from: i5.I8 */
/* loaded from: classes3.dex */
public final class C7883I8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public /* synthetic */ Object f32486A;

    /* renamed from: B */
    public final /* synthetic */ C7893J8 f32487B;

    /* renamed from: C */
    public final /* synthetic */ String f32488C;

    /* renamed from: D */
    public final /* synthetic */ int f32489D;

    /* renamed from: E */
    public final /* synthetic */ String f32490E;

    /* renamed from: F */
    public final /* synthetic */ String f32491F;

    /* renamed from: q */
    public InterfaceC7641I f32492q;

    /* renamed from: r */
    public InterfaceC7641I f32493r;

    /* renamed from: s */
    public Object f32494s;

    /* renamed from: t */
    public Object f32495t;

    /* renamed from: u */
    public EpisodesResult f32496u;

    /* renamed from: v */
    public EpisodesResult f32497v;

    /* renamed from: w */
    public boolean f32498w;

    /* renamed from: x */
    public int f32499x;

    /* renamed from: y */
    public int f32500y;

    /* renamed from: z */
    public int f32501z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7883I8(C7893J8 c7893j8, String str, int i8, String str2, String str3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32487B = c7893j8;
        this.f32488C = str;
        this.f32489D = i8;
        this.f32490E = str2;
        this.f32491F = str3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7883I8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7883I8 c7883i8 = new C7883I8(this.f32487B, this.f32488C, this.f32489D, this.f32490E, this.f32491F, interfaceC2717d);
        c7883i8.f32486A = obj;
        return c7883i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0682 A[Catch: Exception -> 0x003c, TryCatch #3 {Exception -> 0x003c, blocks: (B:7:0x0037, B:11:0x0057, B:14:0x0747, B:16:0x074b, B:17:0x07bd, B:19:0x07d7, B:20:0x0820, B:23:0x0857, B:25:0x085e, B:27:0x086a, B:31:0x0873, B:33:0x08bd, B:35:0x08c3, B:36:0x08d6, B:38:0x08e9, B:41:0x08fc, B:43:0x0920, B:45:0x0926, B:46:0x0929, B:49:0x0902, B:50:0x08ed, B:52:0x08f3, B:53:0x08c8, B:54:0x0943, B:65:0x0082, B:67:0x050a, B:70:0x0559, B:72:0x0567, B:75:0x0572, B:76:0x0576, B:78:0x057c, B:81:0x0590, B:83:0x059a, B:88:0x05a4, B:89:0x05a8, B:91:0x05ae, B:96:0x05c7, B:97:0x05ee, B:99:0x05f6, B:101:0x05fa, B:103:0x0608, B:106:0x0678, B:108:0x0682, B:113:0x06f7, B:114:0x0722, B:119:0x0690, B:120:0x0694, B:122:0x069a, B:125:0x06ae, B:127:0x06b8, B:132:0x06c2, B:133:0x06c6, B:135:0x06cc, B:146:0x0614, B:147:0x0618, B:149:0x061e, B:152:0x063f, B:154:0x0645, B:159:0x064f, B:160:0x0653, B:162:0x0659, B:180:0x00ad, B:182:0x0480, B:183:0x04e4, B:189:0x00d5, B:195:0x0456, B:199:0x0493, B:204:0x00f7, B:227:0x0349, B:228:0x0357, B:278:0x0122, B:282:0x013f, B:284:0x016f, B:287:0x0191, B:291:0x01a2, B:293:0x020b, B:327:0x015f), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x06f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x069a A[Catch: Exception -> 0x003c, TryCatch #3 {Exception -> 0x003c, blocks: (B:7:0x0037, B:11:0x0057, B:14:0x0747, B:16:0x074b, B:17:0x07bd, B:19:0x07d7, B:20:0x0820, B:23:0x0857, B:25:0x085e, B:27:0x086a, B:31:0x0873, B:33:0x08bd, B:35:0x08c3, B:36:0x08d6, B:38:0x08e9, B:41:0x08fc, B:43:0x0920, B:45:0x0926, B:46:0x0929, B:49:0x0902, B:50:0x08ed, B:52:0x08f3, B:53:0x08c8, B:54:0x0943, B:65:0x0082, B:67:0x050a, B:70:0x0559, B:72:0x0567, B:75:0x0572, B:76:0x0576, B:78:0x057c, B:81:0x0590, B:83:0x059a, B:88:0x05a4, B:89:0x05a8, B:91:0x05ae, B:96:0x05c7, B:97:0x05ee, B:99:0x05f6, B:101:0x05fa, B:103:0x0608, B:106:0x0678, B:108:0x0682, B:113:0x06f7, B:114:0x0722, B:119:0x0690, B:120:0x0694, B:122:0x069a, B:125:0x06ae, B:127:0x06b8, B:132:0x06c2, B:133:0x06c6, B:135:0x06cc, B:146:0x0614, B:147:0x0618, B:149:0x061e, B:152:0x063f, B:154:0x0645, B:159:0x064f, B:160:0x0653, B:162:0x0659, B:180:0x00ad, B:182:0x0480, B:183:0x04e4, B:189:0x00d5, B:195:0x0456, B:199:0x0493, B:204:0x00f7, B:227:0x0349, B:228:0x0357, B:278:0x0122, B:282:0x013f, B:284:0x016f, B:287:0x0191, B:291:0x01a2, B:293:0x020b, B:327:0x015f), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x061e A[Catch: Exception -> 0x003c, TryCatch #3 {Exception -> 0x003c, blocks: (B:7:0x0037, B:11:0x0057, B:14:0x0747, B:16:0x074b, B:17:0x07bd, B:19:0x07d7, B:20:0x0820, B:23:0x0857, B:25:0x085e, B:27:0x086a, B:31:0x0873, B:33:0x08bd, B:35:0x08c3, B:36:0x08d6, B:38:0x08e9, B:41:0x08fc, B:43:0x0920, B:45:0x0926, B:46:0x0929, B:49:0x0902, B:50:0x08ed, B:52:0x08f3, B:53:0x08c8, B:54:0x0943, B:65:0x0082, B:67:0x050a, B:70:0x0559, B:72:0x0567, B:75:0x0572, B:76:0x0576, B:78:0x057c, B:81:0x0590, B:83:0x059a, B:88:0x05a4, B:89:0x05a8, B:91:0x05ae, B:96:0x05c7, B:97:0x05ee, B:99:0x05f6, B:101:0x05fa, B:103:0x0608, B:106:0x0678, B:108:0x0682, B:113:0x06f7, B:114:0x0722, B:119:0x0690, B:120:0x0694, B:122:0x069a, B:125:0x06ae, B:127:0x06b8, B:132:0x06c2, B:133:0x06c6, B:135:0x06cc, B:146:0x0614, B:147:0x0618, B:149:0x061e, B:152:0x063f, B:154:0x0645, B:159:0x064f, B:160:0x0653, B:162:0x0659, B:180:0x00ad, B:182:0x0480, B:183:0x04e4, B:189:0x00d5, B:195:0x0456, B:199:0x0493, B:204:0x00f7, B:227:0x0349, B:228:0x0357, B:278:0x0122, B:282:0x013f, B:284:0x016f, B:287:0x0191, B:291:0x01a2, B:293:0x020b, B:327:0x015f), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x074b A[Catch: Exception -> 0x003c, TryCatch #3 {Exception -> 0x003c, blocks: (B:7:0x0037, B:11:0x0057, B:14:0x0747, B:16:0x074b, B:17:0x07bd, B:19:0x07d7, B:20:0x0820, B:23:0x0857, B:25:0x085e, B:27:0x086a, B:31:0x0873, B:33:0x08bd, B:35:0x08c3, B:36:0x08d6, B:38:0x08e9, B:41:0x08fc, B:43:0x0920, B:45:0x0926, B:46:0x0929, B:49:0x0902, B:50:0x08ed, B:52:0x08f3, B:53:0x08c8, B:54:0x0943, B:65:0x0082, B:67:0x050a, B:70:0x0559, B:72:0x0567, B:75:0x0572, B:76:0x0576, B:78:0x057c, B:81:0x0590, B:83:0x059a, B:88:0x05a4, B:89:0x05a8, B:91:0x05ae, B:96:0x05c7, B:97:0x05ee, B:99:0x05f6, B:101:0x05fa, B:103:0x0608, B:106:0x0678, B:108:0x0682, B:113:0x06f7, B:114:0x0722, B:119:0x0690, B:120:0x0694, B:122:0x069a, B:125:0x06ae, B:127:0x06b8, B:132:0x06c2, B:133:0x06c6, B:135:0x06cc, B:146:0x0614, B:147:0x0618, B:149:0x061e, B:152:0x063f, B:154:0x0645, B:159:0x064f, B:160:0x0653, B:162:0x0659, B:180:0x00ad, B:182:0x0480, B:183:0x04e4, B:189:0x00d5, B:195:0x0456, B:199:0x0493, B:204:0x00f7, B:227:0x0349, B:228:0x0357, B:278:0x0122, B:282:0x013f, B:284:0x016f, B:287:0x0191, B:291:0x01a2, B:293:0x020b, B:327:0x015f), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0493 A[Catch: Exception -> 0x003c, TryCatch #3 {Exception -> 0x003c, blocks: (B:7:0x0037, B:11:0x0057, B:14:0x0747, B:16:0x074b, B:17:0x07bd, B:19:0x07d7, B:20:0x0820, B:23:0x0857, B:25:0x085e, B:27:0x086a, B:31:0x0873, B:33:0x08bd, B:35:0x08c3, B:36:0x08d6, B:38:0x08e9, B:41:0x08fc, B:43:0x0920, B:45:0x0926, B:46:0x0929, B:49:0x0902, B:50:0x08ed, B:52:0x08f3, B:53:0x08c8, B:54:0x0943, B:65:0x0082, B:67:0x050a, B:70:0x0559, B:72:0x0567, B:75:0x0572, B:76:0x0576, B:78:0x057c, B:81:0x0590, B:83:0x059a, B:88:0x05a4, B:89:0x05a8, B:91:0x05ae, B:96:0x05c7, B:97:0x05ee, B:99:0x05f6, B:101:0x05fa, B:103:0x0608, B:106:0x0678, B:108:0x0682, B:113:0x06f7, B:114:0x0722, B:119:0x0690, B:120:0x0694, B:122:0x069a, B:125:0x06ae, B:127:0x06b8, B:132:0x06c2, B:133:0x06c6, B:135:0x06cc, B:146:0x0614, B:147:0x0618, B:149:0x061e, B:152:0x063f, B:154:0x0645, B:159:0x064f, B:160:0x0653, B:162:0x0659, B:180:0x00ad, B:182:0x0480, B:183:0x04e4, B:189:0x00d5, B:195:0x0456, B:199:0x0493, B:204:0x00f7, B:227:0x0349, B:228:0x0357, B:278:0x0122, B:282:0x013f, B:284:0x016f, B:287:0x0191, B:291:0x01a2, B:293:0x020b, B:327:0x015f), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x07d7 A[Catch: Exception -> 0x003c, TryCatch #3 {Exception -> 0x003c, blocks: (B:7:0x0037, B:11:0x0057, B:14:0x0747, B:16:0x074b, B:17:0x07bd, B:19:0x07d7, B:20:0x0820, B:23:0x0857, B:25:0x085e, B:27:0x086a, B:31:0x0873, B:33:0x08bd, B:35:0x08c3, B:36:0x08d6, B:38:0x08e9, B:41:0x08fc, B:43:0x0920, B:45:0x0926, B:46:0x0929, B:49:0x0902, B:50:0x08ed, B:52:0x08f3, B:53:0x08c8, B:54:0x0943, B:65:0x0082, B:67:0x050a, B:70:0x0559, B:72:0x0567, B:75:0x0572, B:76:0x0576, B:78:0x057c, B:81:0x0590, B:83:0x059a, B:88:0x05a4, B:89:0x05a8, B:91:0x05ae, B:96:0x05c7, B:97:0x05ee, B:99:0x05f6, B:101:0x05fa, B:103:0x0608, B:106:0x0678, B:108:0x0682, B:113:0x06f7, B:114:0x0722, B:119:0x0690, B:120:0x0694, B:122:0x069a, B:125:0x06ae, B:127:0x06b8, B:132:0x06c2, B:133:0x06c6, B:135:0x06cc, B:146:0x0614, B:147:0x0618, B:149:0x061e, B:152:0x063f, B:154:0x0645, B:159:0x064f, B:160:0x0653, B:162:0x0659, B:180:0x00ad, B:182:0x0480, B:183:0x04e4, B:189:0x00d5, B:195:0x0456, B:199:0x0493, B:204:0x00f7, B:227:0x0349, B:228:0x0357, B:278:0x0122, B:282:0x013f, B:284:0x016f, B:287:0x0191, B:291:0x01a2, B:293:0x020b, B:327:0x015f), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02d3 A[Catch: Exception -> 0x0272, TryCatch #7 {Exception -> 0x0272, blocks: (B:206:0x02ca, B:207:0x02cd, B:209:0x02d3, B:211:0x02db, B:214:0x02f0, B:216:0x0327, B:219:0x032e, B:223:0x033f, B:274:0x0336, B:276:0x0312, B:280:0x026e, B:297:0x0285), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02f0 A[Catch: Exception -> 0x0272, TRY_ENTER, TryCatch #7 {Exception -> 0x0272, blocks: (B:206:0x02ca, B:207:0x02cd, B:209:0x02d3, B:211:0x02db, B:214:0x02f0, B:216:0x0327, B:219:0x032e, B:223:0x033f, B:274:0x0336, B:276:0x0312, B:280:0x026e, B:297:0x0285), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0327 A[Catch: Exception -> 0x0272, TryCatch #7 {Exception -> 0x0272, blocks: (B:206:0x02ca, B:207:0x02cd, B:209:0x02d3, B:211:0x02db, B:214:0x02f0, B:216:0x0327, B:219:0x032e, B:223:0x033f, B:274:0x0336, B:276:0x0312, B:280:0x026e, B:297:0x0285), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0345 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03ab A[Catch: Exception -> 0x037e, TryCatch #1 {Exception -> 0x037e, blocks: (B:191:0x0440, B:192:0x044e, B:259:0x037a, B:260:0x0390, B:236:0x03ab, B:239:0x03ff, B:244:0x0418), top: B:258:0x037a }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03ff A[Catch: Exception -> 0x037e, TryCatch #1 {Exception -> 0x037e, blocks: (B:191:0x0440, B:192:0x044e, B:259:0x037a, B:260:0x0390, B:236:0x03ab, B:239:0x03ff, B:244:0x0418), top: B:258:0x037a }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x036c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0285 A[Catch: Exception -> 0x0272, TryCatch #7 {Exception -> 0x0272, blocks: (B:206:0x02ca, B:207:0x02cd, B:209:0x02d3, B:211:0x02db, B:214:0x02f0, B:216:0x0327, B:219:0x032e, B:223:0x033f, B:274:0x0336, B:276:0x0312, B:280:0x026e, B:297:0x0285), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x08bd A[Catch: Exception -> 0x003c, TryCatch #3 {Exception -> 0x003c, blocks: (B:7:0x0037, B:11:0x0057, B:14:0x0747, B:16:0x074b, B:17:0x07bd, B:19:0x07d7, B:20:0x0820, B:23:0x0857, B:25:0x085e, B:27:0x086a, B:31:0x0873, B:33:0x08bd, B:35:0x08c3, B:36:0x08d6, B:38:0x08e9, B:41:0x08fc, B:43:0x0920, B:45:0x0926, B:46:0x0929, B:49:0x0902, B:50:0x08ed, B:52:0x08f3, B:53:0x08c8, B:54:0x0943, B:65:0x0082, B:67:0x050a, B:70:0x0559, B:72:0x0567, B:75:0x0572, B:76:0x0576, B:78:0x057c, B:81:0x0590, B:83:0x059a, B:88:0x05a4, B:89:0x05a8, B:91:0x05ae, B:96:0x05c7, B:97:0x05ee, B:99:0x05f6, B:101:0x05fa, B:103:0x0608, B:106:0x0678, B:108:0x0682, B:113:0x06f7, B:114:0x0722, B:119:0x0690, B:120:0x0694, B:122:0x069a, B:125:0x06ae, B:127:0x06b8, B:132:0x06c2, B:133:0x06c6, B:135:0x06cc, B:146:0x0614, B:147:0x0618, B:149:0x061e, B:152:0x063f, B:154:0x0645, B:159:0x064f, B:160:0x0653, B:162:0x0659, B:180:0x00ad, B:182:0x0480, B:183:0x04e4, B:189:0x00d5, B:195:0x0456, B:199:0x0493, B:204:0x00f7, B:227:0x0349, B:228:0x0357, B:278:0x0122, B:282:0x013f, B:284:0x016f, B:287:0x0191, B:291:0x01a2, B:293:0x020b, B:327:0x015f), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0943 A[Catch: Exception -> 0x003c, TRY_LEAVE, TryCatch #3 {Exception -> 0x003c, blocks: (B:7:0x0037, B:11:0x0057, B:14:0x0747, B:16:0x074b, B:17:0x07bd, B:19:0x07d7, B:20:0x0820, B:23:0x0857, B:25:0x085e, B:27:0x086a, B:31:0x0873, B:33:0x08bd, B:35:0x08c3, B:36:0x08d6, B:38:0x08e9, B:41:0x08fc, B:43:0x0920, B:45:0x0926, B:46:0x0929, B:49:0x0902, B:50:0x08ed, B:52:0x08f3, B:53:0x08c8, B:54:0x0943, B:65:0x0082, B:67:0x050a, B:70:0x0559, B:72:0x0567, B:75:0x0572, B:76:0x0576, B:78:0x057c, B:81:0x0590, B:83:0x059a, B:88:0x05a4, B:89:0x05a8, B:91:0x05ae, B:96:0x05c7, B:97:0x05ee, B:99:0x05f6, B:101:0x05fa, B:103:0x0608, B:106:0x0678, B:108:0x0682, B:113:0x06f7, B:114:0x0722, B:119:0x0690, B:120:0x0694, B:122:0x069a, B:125:0x06ae, B:127:0x06b8, B:132:0x06c2, B:133:0x06c6, B:135:0x06cc, B:146:0x0614, B:147:0x0618, B:149:0x061e, B:152:0x063f, B:154:0x0645, B:159:0x064f, B:160:0x0653, B:162:0x0659, B:180:0x00ad, B:182:0x0480, B:183:0x04e4, B:189:0x00d5, B:195:0x0456, B:199:0x0493, B:204:0x00f7, B:227:0x0349, B:228:0x0357, B:278:0x0122, B:282:0x013f, B:284:0x016f, B:287:0x0191, B:291:0x01a2, B:293:0x020b, B:327:0x015f), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x057c A[Catch: Exception -> 0x003c, TryCatch #3 {Exception -> 0x003c, blocks: (B:7:0x0037, B:11:0x0057, B:14:0x0747, B:16:0x074b, B:17:0x07bd, B:19:0x07d7, B:20:0x0820, B:23:0x0857, B:25:0x085e, B:27:0x086a, B:31:0x0873, B:33:0x08bd, B:35:0x08c3, B:36:0x08d6, B:38:0x08e9, B:41:0x08fc, B:43:0x0920, B:45:0x0926, B:46:0x0929, B:49:0x0902, B:50:0x08ed, B:52:0x08f3, B:53:0x08c8, B:54:0x0943, B:65:0x0082, B:67:0x050a, B:70:0x0559, B:72:0x0567, B:75:0x0572, B:76:0x0576, B:78:0x057c, B:81:0x0590, B:83:0x059a, B:88:0x05a4, B:89:0x05a8, B:91:0x05ae, B:96:0x05c7, B:97:0x05ee, B:99:0x05f6, B:101:0x05fa, B:103:0x0608, B:106:0x0678, B:108:0x0682, B:113:0x06f7, B:114:0x0722, B:119:0x0690, B:120:0x0694, B:122:0x069a, B:125:0x06ae, B:127:0x06b8, B:132:0x06c2, B:133:0x06c6, B:135:0x06cc, B:146:0x0614, B:147:0x0618, B:149:0x061e, B:152:0x063f, B:154:0x0645, B:159:0x064f, B:160:0x0653, B:162:0x0659, B:180:0x00ad, B:182:0x0480, B:183:0x04e4, B:189:0x00d5, B:195:0x0456, B:199:0x0493, B:204:0x00f7, B:227:0x0349, B:228:0x0357, B:278:0x0122, B:282:0x013f, B:284:0x016f, B:287:0x0191, B:291:0x01a2, B:293:0x020b, B:327:0x015f), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x05f6 A[Catch: Exception -> 0x003c, TryCatch #3 {Exception -> 0x003c, blocks: (B:7:0x0037, B:11:0x0057, B:14:0x0747, B:16:0x074b, B:17:0x07bd, B:19:0x07d7, B:20:0x0820, B:23:0x0857, B:25:0x085e, B:27:0x086a, B:31:0x0873, B:33:0x08bd, B:35:0x08c3, B:36:0x08d6, B:38:0x08e9, B:41:0x08fc, B:43:0x0920, B:45:0x0926, B:46:0x0929, B:49:0x0902, B:50:0x08ed, B:52:0x08f3, B:53:0x08c8, B:54:0x0943, B:65:0x0082, B:67:0x050a, B:70:0x0559, B:72:0x0567, B:75:0x0572, B:76:0x0576, B:78:0x057c, B:81:0x0590, B:83:0x059a, B:88:0x05a4, B:89:0x05a8, B:91:0x05ae, B:96:0x05c7, B:97:0x05ee, B:99:0x05f6, B:101:0x05fa, B:103:0x0608, B:106:0x0678, B:108:0x0682, B:113:0x06f7, B:114:0x0722, B:119:0x0690, B:120:0x0694, B:122:0x069a, B:125:0x06ae, B:127:0x06b8, B:132:0x06c2, B:133:0x06c6, B:135:0x06cc, B:146:0x0614, B:147:0x0618, B:149:0x061e, B:152:0x063f, B:154:0x0645, B:159:0x064f, B:160:0x0653, B:162:0x0659, B:180:0x00ad, B:182:0x0480, B:183:0x04e4, B:189:0x00d5, B:195:0x0456, B:199:0x0493, B:204:0x00f7, B:227:0x0349, B:228:0x0357, B:278:0x0122, B:282:0x013f, B:284:0x016f, B:287:0x0191, B:291:0x01a2, B:293:0x020b, B:327:0x015f), top: B:2:0x002c }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7893J8 c7893j8;
        Object obj2;
        InterfaceC7631D interfaceC7631D;
        String str;
        String str2;
        String m13540l;
        Category category;
        String m19478f;
        String str3;
        String str4;
        boolean m9023c;
        Category category2;
        boolean z8;
        C1157z c1157z;
        EnumC2975a enumC2975a;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Object m11628F;
        InterfaceC7641I interfaceC7641I;
        InterfaceC7641I interfaceC7641I2;
        InterfaceC9495S interfaceC9495S;
        InterfaceC7641I interfaceC7641I3;
        boolean z9;
        String str11;
        Category category3;
        Object m11629G;
        int i8;
        C8183o2 c8183o2;
        int i9;
        C0914m m13777a;
        boolean z10;
        EpisodesResult episodesResult;
        C1157z c1157z2;
        boolean z11;
        String str12;
        C7893J8 c7893j82;
        EpisodesResult episodesResult2;
        C12221l1 c12221l1;
        EpisodesResult m19385E;
        EnumC2975a enumC2975a2;
        String str13;
        EnumC2975a enumC2975a3;
        InterfaceC9495S interfaceC9495S2;
        int i10;
        int i11;
        InterfaceC7641I interfaceC7641I4;
        InterfaceC7641I interfaceC7641I5;
        InterfaceC7641I interfaceC7641I6;
        EpisodesResult episodesResult3;
        Object mo13253A;
        int i12;
        int i13;
        C0914m c0914m;
        EpisodesResult episodesResult4;
        EpisodesResult episodesResult5;
        InterfaceC7641I interfaceC7641I7;
        EpisodesResult episodesResult6;
        String str14;
        Throwable m1988a;
        int i14;
        int i15;
        Object m13230k;
        Object m13488e;
        InterfaceC7641I interfaceC7641I8;
        InterfaceC9495S interfaceC9495S3;
        EpisodesResult episodesResult7;
        Category category4;
        int i16;
        Category category5;
        String str15;
        Object mo13253A2;
        EnumC2975a enumC2975a4;
        EpisodesResult episodesResult8;
        InterfaceC7641I interfaceC7641I9;
        int i17;
        List<ProviderData> providers;
        Iterator it;
        boolean z12;
        List<ProviderData> providers2;
        Iterator it2;
        boolean z13;
        boolean z14;
        List<ProviderData> providers3;
        Iterator it3;
        Media media;
        String str16;
        Category category6;
        String m13539k;
        String str17;
        int i18;
        List m13518T;
        List list;
        String str18;
        Category category7;
        SourceVariant sourceVariant;
        List list2;
        EpisodeItem episodeItem;
        String str19;
        List list3;
        EpisodeItem episodeItem2;
        List list4;
        List list5;
        double number;
        List list6;
        boolean z15;
        String displayNumber;
        String str20;
        Category category8;
        String str21;
        C7883I8 c7883i8 = this;
        String str22 = c7883i8.f32488C;
        EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
        int i19 = c7883i8.f32501z;
        C1157z c1157z3 = C1157z.f3959m;
        String str23 = c7883i8.f32490E;
        int i20 = c7883i8.f32489D;
        C7893J8 c7893j83 = c7883i8.f32487B;
        try {
            try {
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e8) {
            e = e8;
        }
        switch (i19) {
            case 0:
                AbstractC4759u.m7881Y(obj);
                interfaceC7631D = (InterfaceC7631D) c7883i8.f32486A;
                str = "Watch auto start id=";
                str2 = "Watch miruro episodes still pending after 8000ms id=";
                c7893j83.f32587c.m15772i(C3530u.f12819a);
                c7893j83.f32591e.m15772i(null);
                C2880c2 c2880c2 = C2880c2.f10210a;
                c7883i8.f32486A = interfaceC7631D;
                c7883i8.f32501z = 1;
                if (C2880c2.m5164g(c7883i8) == enumC2975a5) {
                    return enumC2975a5;
                }
                C2880c2 c2880c22 = C2880c2.f10210a;
                String str24 = (String) C2880c2.f10297o2.getValue();
                c7893j83.f32609n = str24;
                m13540l = AbstractC7913L8.m13540l(str24, str22);
                C12263z1 c12263z1 = C12263z1.f51811a;
                category = c7893j83.f32597h;
                m19478f = C12263z1.m19478f(AbstractC12248u1.m19463c(category, c7893j83.f32603k == null));
                if (AbstractC5444k.m9023c(m13540l, "auto") && m19478f != null) {
                    m13540l = m19478f;
                }
                c7893j83.f32611o = m13540l;
                C3057n0 c3057n0 = C3057n0.f11008a;
                str3 = c7893j83.f32611o;
                c3057n0.m5415e("Watch preferred server route=" + str22 + " stored=" + str24 + " selected=" + str3);
                StringBuilder sb = new StringBuilder("Watch episodes load start id=");
                sb.append(i20);
                c3057n0.m5415e(sb.toString());
                C9528m0 m15748b = AbstractC9502Z.m15748b(new EpisodesResult(c1157z3, null, 2, null));
                C7643J m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C7873H8(i20, null, c7893j83), 3);
                C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C7853F8(c7893j83, i20, m15748b, null), 3);
                C7643J m13224e3 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C7863G8(i20, null, c7893j83), 3);
                str4 = c7893j83.f32611o;
                m9023c = AbstractC5444k.m9023c(str4, "auto");
                int i21 = (c7893j83.f32603k == null || !((Boolean) C2880c2.f10319t.getValue()).booleanValue()) ? 0 : 1;
                if (m9023c) {
                    str10 = "Watch fast catalog id=";
                    str8 = str2;
                    str5 = "Watch native catalog ready before Miruro id=";
                    c7893j8 = c7893j83;
                    str9 = str;
                    str6 = "Watch miruro episodes failed id=";
                    c1157z = c1157z3;
                    str7 = " providers=";
                    enumC2975a = enumC2975a5;
                    boolean z16 = i21;
                    str11 = c7893j8.f32611o;
                    category3 = c7893j8.f32597h;
                    Double m12381w0 = AbstractC7055v.m12381w0(str23);
                    c7883i8.f32486A = m15748b;
                    c7883i8.f32492q = m13224e;
                    c7883i8.f32493r = m13224e2;
                    c7883i8.f32494s = m13224e3;
                    c7883i8.f32498w = m9023c;
                    c7883i8.f32499x = z16 ? 1 : 0;
                    c7883i8.f32501z = 3;
                    m11629G = AbstractC6569A.m11629G(m13224e3, m13224e2, str11, category3, m12381w0, z16, 8000L, c7883i8);
                    if (m11629G != enumC2975a) {
                        interfaceC7641I = m13224e3;
                        interfaceC7641I2 = m13224e2;
                        interfaceC9495S = m15748b;
                        interfaceC7641I3 = m13224e;
                        z9 = m9023c;
                        i14 = z16;
                        c8183o2 = (C8183o2) m11629G;
                        i9 = i14;
                        m13777a = c8183o2.m13777a();
                        if (m13777a != null) {
                            C3057n0.f11008a.m5419t(str6 + i20, m1988a);
                        }
                        z10 = c8183o2.f34924c;
                        if (!z10) {
                        }
                        if (m13777a != null) {
                        }
                        c1157z2 = c1157z;
                        episodesResult = new EpisodesResult(c1157z2, null, 2, null);
                        if (episodesResult.isEmpty()) {
                        }
                        z11 = z9;
                        c7893j83 = c7893j8;
                        C12263z1 c12263z12 = C12263z1.f51811a;
                        str12 = c7893j83.f32611o;
                        if (C12263z1.m19482j(str12) == EnumC12257x1.f51790n) {
                        }
                        EpisodesResult episodesResult9 = c8183o2.f34923b;
                        if (z11) {
                        }
                        m19385E = null;
                        if (m19385E == null) {
                        }
                        if (m19385E == null) {
                        }
                        Double m12381w02 = AbstractC7055v.m12381w0(str23);
                        c7883i8.f32486A = interfaceC9495S;
                        c7883i8.f32492q = interfaceC7641I6;
                        c7883i8.f32493r = interfaceC7641I7;
                        c7883i8.f32494s = interfaceC7641I;
                        c7883i8.f32495t = c0914m;
                        c7883i8.f32496u = episodesResult5;
                        c7883i8.f32497v = episodesResult4;
                        c7883i8.f32499x = i13;
                        c7883i8.f32500y = i12;
                        InterfaceC9495S interfaceC9495S4 = interfaceC9495S;
                        c7883i8.f32501z = 6;
                        m13488e = C7893J8.m13488e(c7893j83, i20, episodesResult6, m12381w02, c7883i8);
                        if (m13488e == enumC2975a3) {
                        }
                    }
                } else {
                    try {
                        category2 = c7893j83.f32597h;
                        Double m12381w03 = AbstractC7055v.m12381w0(str23);
                        c7883i8.f32486A = m15748b;
                        try {
                            c7883i8.f32492q = m13224e;
                            c7883i8.f32493r = m13224e2;
                            c7883i8.f32494s = m13224e3;
                            c7883i8.f32498w = m9023c;
                            c7883i8.f32499x = i21;
                            c7883i8.f32501z = 2;
                            z8 = i21;
                            c1157z = c1157z3;
                            enumC2975a = enumC2975a5;
                            str5 = "Watch native catalog ready before Miruro id=";
                            c7893j8 = c7893j83;
                            str6 = "Watch miruro episodes failed id=";
                            String str25 = str;
                            str7 = " providers=";
                            str8 = str2;
                            str9 = str25;
                            str10 = "Watch fast catalog id=";
                            try {
                                m11628F = AbstractC6569A.m11628F(m13224e3, m15748b, m13224e2, category2, m12381w03, z8, 8000L, 400L, this);
                                c7883i8 = this;
                            } catch (Exception e9) {
                                e = e9;
                                c7883i8 = this;
                                obj2 = "stage";
                                c7893j83 = c7893j8;
                                AbstractC1302e.m2715Y(e);
                                c7893j83.f32591e.m15772i(null);
                                c7893j83.f32587c.m15772i(new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11370G, new Object[0], AbstractC1125G.m2226e0(AbstractC5779a.m9579W("key", c7883i8.f32491F), AbstractC5779a.m9579W(obj2, "start")))));
                                return C0900B.f3255a;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            c7893j8 = c7893j83;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        obj2 = "stage";
                        AbstractC1302e.m2715Y(e);
                        c7893j83.f32591e.m15772i(null);
                        c7893j83.f32587c.m15772i(new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11370G, new Object[0], AbstractC1125G.m2226e0(AbstractC5779a.m9579W("key", c7883i8.f32491F), AbstractC5779a.m9579W(obj2, "start")))));
                        return C0900B.f3255a;
                    }
                    if (m11628F != enumC2975a) {
                        interfaceC7641I = m13224e3;
                        interfaceC7641I2 = m13224e2;
                        interfaceC9495S = m15748b;
                        interfaceC7641I3 = m13224e;
                        z9 = m9023c;
                        i8 = z8;
                        c8183o2 = (C8183o2) m11628F;
                        i9 = i8;
                        m13777a = c8183o2.m13777a();
                        if (m13777a != null && (m1988a = C0914m.m1988a(m13777a.f3271m)) != null) {
                            C3057n0.f11008a.m5419t(str6 + i20, m1988a);
                        }
                        z10 = c8183o2.f34924c;
                        if (!z10) {
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            str14 = c7893j8.f32611o;
                            c3057n02.m5415e(str5 + i20 + " provider=" + str14);
                        } else if (m13777a == null) {
                            C3057n0.f11008a.m5415e(str8 + i20);
                        }
                        if (m13777a != null) {
                            Object obj3 = m13777a.f3271m;
                            if (obj3 instanceof C0913l) {
                                obj3 = null;
                            }
                            episodesResult = (EpisodesResult) obj3;
                            if (episodesResult != null) {
                                c1157z2 = c1157z;
                                if (episodesResult.isEmpty() || z10) {
                                    z11 = z9;
                                    c7893j83 = c7893j8;
                                } else {
                                    c7893j83 = c7893j8;
                                    z11 = z9;
                                    c7893j83.f32591e.m15772i("The main source looks down right now. Trying other sources…");
                                }
                                C12263z1 c12263z122 = C12263z1.f51811a;
                                str12 = c7893j83.f32611o;
                                int i22 = C12263z1.m19482j(str12) == EnumC12257x1.f51790n ? 1 : 0;
                                EpisodesResult episodesResult92 = c8183o2.f34923b;
                                if (z11) {
                                    try {
                                        C12221l1 c12221l12 = c7893j83.f32585b;
                                        if (episodesResult92 == null) {
                                            episodesResult2 = episodesResult92;
                                            try {
                                                c7893j82 = c7893j83;
                                                c12221l1 = c12221l12;
                                                try {
                                                    episodesResult92 = new EpisodesResult(c1157z2, null, 2, null);
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    obj2 = "stage";
                                                    c7893j83 = c7893j82;
                                                    AbstractC1302e.m2715Y(e);
                                                    c7893j83.f32591e.m15772i(null);
                                                    c7893j83.f32587c.m15772i(new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11370G, new Object[0], AbstractC1125G.m2226e0(AbstractC5779a.m9579W("key", c7883i8.f32491F), AbstractC5779a.m9579W(obj2, "start")))));
                                                    return C0900B.f3255a;
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                obj2 = "stage";
                                                AbstractC1302e.m2715Y(e);
                                                c7893j83.f32591e.m15772i(null);
                                                c7893j83.f32587c.m15772i(new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11370G, new Object[0], AbstractC1125G.m2226e0(AbstractC5779a.m9579W("key", c7883i8.f32491F), AbstractC5779a.m9579W(obj2, "start")))));
                                                return C0900B.f3255a;
                                            }
                                        } else {
                                            episodesResult2 = episodesResult92;
                                            c7893j82 = c7893j83;
                                            c12221l1 = c12221l12;
                                        }
                                        c12221l1.getClass();
                                        m19385E = C12221l1.m19385E(episodesResult, episodesResult92);
                                    } catch (Exception e14) {
                                        e = e14;
                                        c7893j82 = c7893j83;
                                        obj2 = "stage";
                                        c7893j83 = c7893j82;
                                        AbstractC1302e.m2715Y(e);
                                        c7893j83.f32591e.m15772i(null);
                                        c7893j83.f32587c.m15772i(new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11370G, new Object[0], AbstractC1125G.m2226e0(AbstractC5779a.m9579W("key", c7883i8.f32491F), AbstractC5779a.m9579W(obj2, "start")))));
                                        return C0900B.f3255a;
                                    }
                                    if (!m19385E.isEmpty()) {
                                        if (m19385E == null) {
                                            C3057n0 c3057n03 = C3057n0.f11008a;
                                            String m2306R0 = AbstractC1147p.m2306R0(m19385E.getProviderNames(), null, null, null, 0, null, null, 63);
                                            enumC2975a2 = enumC2975a;
                                            StringBuilder sb2 = new StringBuilder(str9);
                                            sb2.append(i20);
                                            sb2.append(" nativeFirst=");
                                            sb2.append(z10);
                                            str13 = str7;
                                            sb2.append(str13);
                                            sb2.append(m2306R0);
                                            c3057n03.m5415e(sb2.toString());
                                        } else {
                                            enumC2975a2 = enumC2975a;
                                            str13 = str7;
                                        }
                                        if (m19385E == null) {
                                            episodesResult5 = episodesResult;
                                            c7893j83 = c7893j82;
                                            enumC2975a3 = enumC2975a2;
                                            interfaceC7641I7 = interfaceC7641I2;
                                            interfaceC7641I6 = interfaceC7641I3;
                                            episodesResult6 = m19385E;
                                            i12 = i22;
                                            i13 = i9;
                                            c0914m = m13777a;
                                            episodesResult4 = episodesResult6;
                                        } else if (!episodesResult.isEmpty() && i22 == 0) {
                                            EpisodesResult episodesResult10 = m19385E;
                                            i12 = i22;
                                            i13 = i9;
                                            c0914m = m13777a;
                                            episodesResult4 = episodesResult10;
                                            episodesResult5 = episodesResult;
                                            c7893j83 = c7893j82;
                                            enumC2975a3 = enumC2975a2;
                                            interfaceC7641I7 = interfaceC7641I2;
                                            interfaceC7641I6 = interfaceC7641I3;
                                            episodesResult6 = episodesResult5;
                                        } else if (episodesResult2 == null) {
                                            c7883i8.f32486A = interfaceC9495S;
                                            c7883i8.f32492q = interfaceC7641I3;
                                            c7883i8.f32493r = interfaceC7641I2;
                                            c7883i8.f32494s = interfaceC7641I;
                                            c7883i8.f32495t = m13777a;
                                            c7883i8.f32496u = episodesResult;
                                            c7883i8.f32497v = m19385E;
                                            c7883i8.f32499x = i9;
                                            c7883i8.f32500y = i22;
                                            c7883i8.f32501z = 4;
                                            mo13253A = interfaceC7641I2.mo13253A(c7883i8);
                                            enumC2975a3 = enumC2975a2;
                                            if (mo13253A == enumC2975a3) {
                                                return enumC2975a3;
                                            }
                                            InterfaceC7641I interfaceC7641I10 = interfaceC7641I3;
                                            interfaceC9495S2 = interfaceC9495S;
                                            i10 = i22;
                                            i11 = i9;
                                            interfaceC7641I4 = interfaceC7641I;
                                            interfaceC7641I5 = interfaceC7641I2;
                                            interfaceC7641I6 = interfaceC7641I10;
                                            episodesResult3 = (EpisodesResult) mo13253A;
                                            if (episodesResult3.isEmpty()) {
                                                c7893j83 = c7893j82;
                                                C12221l1 c12221l13 = c7893j83.f32585b;
                                                c7883i8.f32486A = interfaceC9495S2;
                                                c7883i8.f32492q = interfaceC7641I6;
                                                c7883i8.f32493r = interfaceC7641I5;
                                                c7883i8.f32494s = interfaceC7641I4;
                                                c7883i8.f32495t = m13777a;
                                                c7883i8.f32496u = episodesResult;
                                                c7883i8.f32497v = m19385E;
                                                c7883i8.f32499x = i11;
                                                c7883i8.f32500y = i10;
                                                c7883i8.f32501z = 5;
                                                c12221l13.getClass();
                                                i15 = i11;
                                                m13230k = AbstractC7635F.m13230k(new C12193c0(c12221l13, i20, null), c7883i8);
                                                if (m13230k == enumC2975a3) {
                                                    return enumC2975a3;
                                                }
                                                c7893j83.f32606l0 = true;
                                                episodesResult5 = episodesResult;
                                                interfaceC7641I7 = interfaceC7641I5;
                                                interfaceC7641I = interfaceC7641I4;
                                                c0914m = m13777a;
                                                episodesResult4 = m19385E;
                                                i12 = i10;
                                                interfaceC9495S = interfaceC9495S2;
                                                episodesResult6 = (EpisodesResult) m13230k;
                                                i13 = i15;
                                            } else {
                                                int i23 = i11;
                                                c7893j83 = c7893j82;
                                                int i24 = i10;
                                                EpisodesResult episodesResult11 = m19385E;
                                                C3057n0.f11008a.m5415e(str10 + i20 + str13 + AbstractC1147p.m2306R0(episodesResult3.getProviderNames(), null, null, null, 0, null, null, 63));
                                                c7893j83.f32585b.getClass();
                                                InterfaceC9495S interfaceC9495S5 = interfaceC9495S2;
                                                episodesResult6 = C12221l1.m19385E(episodesResult, episodesResult3);
                                                interfaceC9495S = interfaceC9495S5;
                                                episodesResult5 = episodesResult;
                                                i13 = i23;
                                                i12 = i24;
                                                interfaceC7641I7 = interfaceC7641I5;
                                                interfaceC7641I = interfaceC7641I4;
                                                c0914m = m13777a;
                                                episodesResult4 = episodesResult11;
                                            }
                                        } else {
                                            enumC2975a3 = enumC2975a2;
                                            InterfaceC7641I interfaceC7641I11 = interfaceC7641I3;
                                            interfaceC9495S2 = interfaceC9495S;
                                            i10 = i22;
                                            i11 = i9;
                                            interfaceC7641I4 = interfaceC7641I;
                                            interfaceC7641I5 = interfaceC7641I2;
                                            interfaceC7641I6 = interfaceC7641I11;
                                            episodesResult3 = episodesResult2;
                                            if (episodesResult3.isEmpty()) {
                                            }
                                        }
                                        Double m12381w022 = AbstractC7055v.m12381w0(str23);
                                        c7883i8.f32486A = interfaceC9495S;
                                        c7883i8.f32492q = interfaceC7641I6;
                                        c7883i8.f32493r = interfaceC7641I7;
                                        c7883i8.f32494s = interfaceC7641I;
                                        c7883i8.f32495t = c0914m;
                                        c7883i8.f32496u = episodesResult5;
                                        c7883i8.f32497v = episodesResult4;
                                        c7883i8.f32499x = i13;
                                        c7883i8.f32500y = i12;
                                        InterfaceC9495S interfaceC9495S42 = interfaceC9495S;
                                        c7883i8.f32501z = 6;
                                        m13488e = C7893J8.m13488e(c7893j83, i20, episodesResult6, m12381w022, c7883i8);
                                        if (m13488e == enumC2975a3) {
                                            return enumC2975a3;
                                        }
                                        interfaceC7641I8 = interfaceC7641I6;
                                        interfaceC9495S3 = interfaceC9495S42;
                                        episodesResult7 = (EpisodesResult) m13488e;
                                        int i25 = i13;
                                        EnumC2975a enumC2975a6 = enumC2975a3;
                                        InterfaceC7641I interfaceC7641I12 = interfaceC7641I8;
                                        C3057n0.f11008a.m5415e("Watch episodes load success id=" + i20 + str13 + AbstractC1147p.m2306R0(episodesResult7.getProviders(), null, null, null, 0, null, new C8077d6(10), 31));
                                        c7893j83.f32610n0 = episodesResult7;
                                        category4 = c7893j83.f32597h;
                                        if (category4 == Category.SUB && i25 != 0) {
                                            Double m12381w04 = AbstractC7055v.m12381w0(str23);
                                            providers3 = episodesResult7.getProviders();
                                            if ((providers3 instanceof Collection) || !providers3.isEmpty()) {
                                                it3 = providers3.iterator();
                                                while (it3.hasNext()) {
                                                    ProviderData providerData = (ProviderData) it3.next();
                                                    if (!providerData.getDub().isEmpty()) {
                                                        if (m12381w04 != null) {
                                                            List<EpisodeItem> dub = providerData.getDub();
                                                            if (!(dub instanceof Collection) || !dub.isEmpty()) {
                                                                Iterator<T> it4 = dub.iterator();
                                                                while (it4.hasNext()) {
                                                                    Iterator it5 = it3;
                                                                    i16 = i12;
                                                                    if (!AbstractC5444k.m9021a(((EpisodeItem) it4.next()).getNumber(), m12381w04)) {
                                                                        it3 = it5;
                                                                        i12 = i16;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            i16 = i12;
                                                        }
                                                        c7893j83.f32597h = Category.DUB;
                                                        c7893j83.f32599i = SourceVariant.DUB;
                                                        C3057n0.f11008a.m5415e("Watch category upgraded to dub (prefer dub) id=" + i20);
                                                        category5 = c7893j83.f32597h;
                                                        if (category5 == Category.DUB && c7893j83.f32603k == null) {
                                                            Double m12381w05 = AbstractC7055v.m12381w0(str23);
                                                            providers = episodesResult7.getProviders();
                                                            if ((providers instanceof Collection) || !providers.isEmpty()) {
                                                                it = providers.iterator();
                                                                while (it.hasNext()) {
                                                                    ProviderData providerData2 = (ProviderData) it.next();
                                                                    C12263z1 c12263z13 = C12263z1.f51811a;
                                                                    List<EpisodeItem> episodes = providerData2.episodes(C12263z1.m19474b(providerData2.getName(), Category.DUB));
                                                                    if (!episodes.isEmpty()) {
                                                                        if (m12381w05 != null) {
                                                                            List<EpisodeItem> list7 = episodes;
                                                                            if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                                                                                Iterator it6 = list7.iterator();
                                                                                while (it6.hasNext()) {
                                                                                    Iterator it7 = it;
                                                                                    Iterator it8 = it6;
                                                                                    if (!AbstractC5444k.m9021a(((EpisodeItem) it6.next()).getNumber(), m12381w05)) {
                                                                                        it = it7;
                                                                                        it6 = it8;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        z12 = true;
                                                                        providers2 = episodesResult7.getProviders();
                                                                        if ((providers2 instanceof Collection) || !providers2.isEmpty()) {
                                                                            it2 = providers2.iterator();
                                                                            while (it2.hasNext()) {
                                                                                ProviderData providerData3 = (ProviderData) it2.next();
                                                                                if (!providerData3.getSub().isEmpty()) {
                                                                                    if (m12381w05 != null) {
                                                                                        List<EpisodeItem> sub = providerData3.getSub();
                                                                                        if (!(sub instanceof Collection) || !sub.isEmpty()) {
                                                                                            Iterator<T> it9 = sub.iterator();
                                                                                            while (it9.hasNext()) {
                                                                                                z13 = z12;
                                                                                                Iterator it10 = it2;
                                                                                                if (!AbstractC5444k.m9021a(((EpisodeItem) it9.next()).getNumber(), m12381w05)) {
                                                                                                    z12 = z13;
                                                                                                    it2 = it10;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        z13 = z12;
                                                                                    }
                                                                                    z14 = true;
                                                                                    if (!z13 && z14) {
                                                                                        c7893j83.f32597h = Category.SUB;
                                                                                        c7893j83.f32599i = SourceVariant.GENERIC_SUB;
                                                                                        C3057n0 c3057n04 = C3057n0.f11008a;
                                                                                        StringBuilder sb3 = new StringBuilder();
                                                                                        sb3.append("Watch category fell back to sub (no dub for episode) id=");
                                                                                        sb3.append(i20);
                                                                                        sb3.append(" episode=");
                                                                                        str15 = str23;
                                                                                        sb3.append(str15);
                                                                                        c3057n04.m5415e(sb3.toString());
                                                                                        c7883i8.f32486A = interfaceC9495S3;
                                                                                        c7883i8.f32492q = interfaceC7641I7;
                                                                                        c7883i8.f32493r = interfaceC7641I;
                                                                                        c7883i8.f32494s = c0914m;
                                                                                        c7883i8.f32495t = episodesResult5;
                                                                                        c7883i8.f32496u = episodesResult4;
                                                                                        c7883i8.f32497v = episodesResult7;
                                                                                        c7883i8.f32499x = i16;
                                                                                        c7883i8.f32501z = 7;
                                                                                        mo13253A2 = interfaceC7641I12.mo13253A(c7883i8);
                                                                                        enumC2975a4 = enumC2975a6;
                                                                                        if (mo13253A2 == enumC2975a4) {
                                                                                            return enumC2975a4;
                                                                                        }
                                                                                        episodesResult8 = episodesResult7;
                                                                                        interfaceC7641I9 = interfaceC7641I7;
                                                                                        i17 = i16;
                                                                                        InterfaceC9495S interfaceC9495S6 = interfaceC9495S3;
                                                                                        media = (Media) mo13253A2;
                                                                                        if (media != null) {
                                                                                            c7893j83.f32617r = media.getTitle().getPreferred();
                                                                                            c7893j83.f32619s = media.getCoverImage().getBest();
                                                                                            c7893j83.f32621t = media.getFormat();
                                                                                            c7893j83.f32623u = media.getCountryOfOrigin();
                                                                                            c7893j83.f32625v = media.getAverageScore();
                                                                                            c7893j83.f32626w = media.getPopularity();
                                                                                            c7893j83.f32627x = media.getDescription();
                                                                                            c7893j83.f32628y = media.getEpisodes();
                                                                                            c7893j83.f32629z = media.getStatus();
                                                                                            C3057n0 c3057n05 = C3057n0.f11008a;
                                                                                            str21 = c7893j83.f32617r;
                                                                                            c3057n05.m5415e("Watch animeInfo success id=" + i20 + " title=" + AbstractC7049p.m12332D1(80, str21));
                                                                                            C7893J8.m13498o(c7893j83, media);
                                                                                        }
                                                                                        str16 = c7893j83.f32611o;
                                                                                        category6 = c7893j83.f32597h;
                                                                                        m13539k = AbstractC7913L8.m13539k(str16, category6, episodesResult8, AbstractC7055v.m12381w0(str15));
                                                                                        str17 = c7893j83.f32611o;
                                                                                        if (AbstractC5444k.m9023c(m13539k, str17)) {
                                                                                            C3057n0 c3057n06 = C3057n0.f11008a;
                                                                                            str20 = c7893j83.f32611o;
                                                                                            category8 = c7893j83.f32597h;
                                                                                            String api = category8.getApi();
                                                                                            StringBuilder sb4 = new StringBuilder();
                                                                                            i18 = i17;
                                                                                            sb4.append("Watch preferred server ");
                                                                                            sb4.append(str20);
                                                                                            sb4.append(" has no ");
                                                                                            sb4.append(api);
                                                                                            sb4.append(" for episode=");
                                                                                            sb4.append(str15);
                                                                                            sb4.append(" id=");
                                                                                            sb4.append(i20);
                                                                                            sb4.append("; falling back to ");
                                                                                            sb4.append(m13539k);
                                                                                            c3057n06.m5415e(sb4.toString());
                                                                                            c7893j83.f32611o = m13539k;
                                                                                        } else {
                                                                                            i18 = i17;
                                                                                        }
                                                                                        m13518T = c7893j83.m13518T(episodesResult8, AbstractC7055v.m12381w0(str15));
                                                                                        c7893j83.f32613p = m13518T;
                                                                                        C3057n0 c3057n07 = C3057n0.f11008a;
                                                                                        list = c7893j83.f32613p;
                                                                                        int size = list.size();
                                                                                        str18 = c7893j83.f32611o;
                                                                                        category7 = c7893j83.f32597h;
                                                                                        String api2 = category7.getApi();
                                                                                        sourceVariant = c7893j83.f32599i;
                                                                                        String route = sourceVariant.getRoute();
                                                                                        list2 = c7893j83.f32613p;
                                                                                        episodeItem = (EpisodeItem) AbstractC1147p.m2301M0(list2);
                                                                                        str19 = "none";
                                                                                        if (episodeItem != null || (r10 = episodeItem.getDisplayNumber()) == null) {
                                                                                            String str26 = "none";
                                                                                        }
                                                                                        list3 = c7893j83.f32613p;
                                                                                        episodeItem2 = (EpisodeItem) AbstractC1147p.m2308T0(list3);
                                                                                        if (episodeItem2 != null && (displayNumber = episodeItem2.getDisplayNumber()) != null) {
                                                                                            str19 = displayNumber;
                                                                                        }
                                                                                        String str27 = str15;
                                                                                        StringBuilder sb5 = new StringBuilder();
                                                                                        EpisodesResult episodesResult12 = episodesResult4;
                                                                                        sb5.append("Watch spine picked size=");
                                                                                        sb5.append(size);
                                                                                        sb5.append(" preferred=");
                                                                                        sb5.append(str18);
                                                                                        sb5.append(" category=");
                                                                                        sb5.append(api2);
                                                                                        sb5.append(" variant=");
                                                                                        sb5.append(route);
                                                                                        sb5.append(" first=");
                                                                                        sb5.append(str26);
                                                                                        sb5.append(" last=");
                                                                                        sb5.append(str19);
                                                                                        c3057n07.m5415e(sb5.toString());
                                                                                        list4 = c7893j83.f32613p;
                                                                                        if (!list4.isEmpty()) {
                                                                                            obj2 = "stage";
                                                                                            try {
                                                                                                AbstractC3656a.m6785J(EnumC3170a.f11364D, new Object[0], null, null, AbstractC1125G.m2226e0(AbstractC5779a.m9579W("anilistId", AbstractC12295c.m19530g(i20)), AbstractC5779a.m9579W(obj2, "spine")), 6);
                                                                                                throw null;
                                                                                            } catch (Exception e15) {
                                                                                                e = e15;
                                                                                                AbstractC1302e.m2715Y(e);
                                                                                                c7893j83.f32591e.m15772i(null);
                                                                                                c7893j83.f32587c.m15772i(new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11370G, new Object[0], AbstractC1125G.m2226e0(AbstractC5779a.m9579W("key", c7883i8.f32491F), AbstractC5779a.m9579W(obj2, "start")))));
                                                                                                return C0900B.f3255a;
                                                                                            }
                                                                                        }
                                                                                        Double m12381w06 = AbstractC7055v.m12381w0(str27);
                                                                                        if (m12381w06 != null) {
                                                                                            number = m12381w06.doubleValue();
                                                                                        } else {
                                                                                            list5 = c7893j83.f32613p;
                                                                                            number = ((EpisodeItem) AbstractC1147p.m2299K0(list5)).getNumber();
                                                                                        }
                                                                                        boolean z17 = AbstractC10102f.f43275g;
                                                                                        list6 = c7893j83.f32613p;
                                                                                        c7893j83.f32608m0 = AbstractC6569A.m11633L(list6.size(), z17);
                                                                                        if (c0914m == null) {
                                                                                            C7893J8.m13497n(c7893j83, i20, interfaceC7641I);
                                                                                        } else if (episodesResult5.isEmpty()) {
                                                                                            C7893J8.m13503t(c7893j83, i20, "initial catalog failed");
                                                                                        }
                                                                                        if (episodesResult12 != null || (i18 == 0 && !episodesResult5.isEmpty())) {
                                                                                            c7893j83.f32584a0 = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j83), null, null, new C7843E8(c7883i8.f32487B, interfaceC7641I9, interfaceC9495S6, c7883i8.f32489D, null), 3);
                                                                                        }
                                                                                        z15 = c7893j83.f32606l0;
                                                                                        if (!z15) {
                                                                                            C7893J8.m13496m(c7893j83, i20);
                                                                                        }
                                                                                        c7883i8.f32486A = null;
                                                                                        c7883i8.f32492q = null;
                                                                                        c7883i8.f32493r = null;
                                                                                        c7883i8.f32494s = null;
                                                                                        c7883i8.f32495t = null;
                                                                                        c7883i8.f32496u = null;
                                                                                        c7883i8.f32497v = null;
                                                                                        c7883i8.f32501z = 8;
                                                                                        if (C7893J8.m13502s(c7893j83, number, c7883i8) == enumC2975a4) {
                                                                                            return enumC2975a4;
                                                                                        }
                                                                                        return C0900B.f3255a;
                                                                                    }
                                                                                }
                                                                                z12 = z12;
                                                                                it2 = it2;
                                                                            }
                                                                        }
                                                                        z13 = z12;
                                                                        z14 = false;
                                                                        if (!z13) {
                                                                            c7893j83.f32597h = Category.SUB;
                                                                            c7893j83.f32599i = SourceVariant.GENERIC_SUB;
                                                                            C3057n0 c3057n042 = C3057n0.f11008a;
                                                                            StringBuilder sb32 = new StringBuilder();
                                                                            sb32.append("Watch category fell back to sub (no dub for episode) id=");
                                                                            sb32.append(i20);
                                                                            sb32.append(" episode=");
                                                                            str15 = str23;
                                                                            sb32.append(str15);
                                                                            c3057n042.m5415e(sb32.toString());
                                                                            c7883i8.f32486A = interfaceC9495S3;
                                                                            c7883i8.f32492q = interfaceC7641I7;
                                                                            c7883i8.f32493r = interfaceC7641I;
                                                                            c7883i8.f32494s = c0914m;
                                                                            c7883i8.f32495t = episodesResult5;
                                                                            c7883i8.f32496u = episodesResult4;
                                                                            c7883i8.f32497v = episodesResult7;
                                                                            c7883i8.f32499x = i16;
                                                                            c7883i8.f32501z = 7;
                                                                            mo13253A2 = interfaceC7641I12.mo13253A(c7883i8);
                                                                            enumC2975a4 = enumC2975a6;
                                                                            if (mo13253A2 == enumC2975a4) {
                                                                            }
                                                                        }
                                                                    }
                                                                    it = it;
                                                                }
                                                            }
                                                            z12 = false;
                                                            providers2 = episodesResult7.getProviders();
                                                            if (providers2 instanceof Collection) {
                                                            }
                                                            it2 = providers2.iterator();
                                                            while (it2.hasNext()) {
                                                            }
                                                            z13 = z12;
                                                            z14 = false;
                                                            if (!z13) {
                                                            }
                                                        }
                                                        str15 = str23;
                                                        c7883i8.f32486A = interfaceC9495S3;
                                                        c7883i8.f32492q = interfaceC7641I7;
                                                        c7883i8.f32493r = interfaceC7641I;
                                                        c7883i8.f32494s = c0914m;
                                                        c7883i8.f32495t = episodesResult5;
                                                        c7883i8.f32496u = episodesResult4;
                                                        c7883i8.f32497v = episodesResult7;
                                                        c7883i8.f32499x = i16;
                                                        c7883i8.f32501z = 7;
                                                        mo13253A2 = interfaceC7641I12.mo13253A(c7883i8);
                                                        enumC2975a4 = enumC2975a6;
                                                        if (mo13253A2 == enumC2975a4) {
                                                        }
                                                    }
                                                    it3 = it3;
                                                    i12 = i12;
                                                }
                                            }
                                        }
                                        i16 = i12;
                                        category5 = c7893j83.f32597h;
                                        if (category5 == Category.DUB) {
                                            Double m12381w052 = AbstractC7055v.m12381w0(str23);
                                            providers = episodesResult7.getProviders();
                                            if (providers instanceof Collection) {
                                            }
                                            it = providers.iterator();
                                            while (it.hasNext()) {
                                            }
                                            z12 = false;
                                            providers2 = episodesResult7.getProviders();
                                            if (providers2 instanceof Collection) {
                                            }
                                            it2 = providers2.iterator();
                                            while (it2.hasNext()) {
                                            }
                                            z13 = z12;
                                            z14 = false;
                                            if (!z13) {
                                            }
                                        }
                                        str15 = str23;
                                        c7883i8.f32486A = interfaceC9495S3;
                                        c7883i8.f32492q = interfaceC7641I7;
                                        c7883i8.f32493r = interfaceC7641I;
                                        c7883i8.f32494s = c0914m;
                                        c7883i8.f32495t = episodesResult5;
                                        c7883i8.f32496u = episodesResult4;
                                        c7883i8.f32497v = episodesResult7;
                                        c7883i8.f32499x = i16;
                                        c7883i8.f32501z = 7;
                                        mo13253A2 = interfaceC7641I12.mo13253A(c7883i8);
                                        enumC2975a4 = enumC2975a6;
                                        if (mo13253A2 == enumC2975a4) {
                                        }
                                    }
                                } else {
                                    episodesResult2 = episodesResult92;
                                    c7893j82 = c7893j83;
                                }
                                m19385E = null;
                                if (m19385E == null) {
                                }
                                if (m19385E == null) {
                                }
                                Double m12381w0222 = AbstractC7055v.m12381w0(str23);
                                c7883i8.f32486A = interfaceC9495S;
                                c7883i8.f32492q = interfaceC7641I6;
                                c7883i8.f32493r = interfaceC7641I7;
                                c7883i8.f32494s = interfaceC7641I;
                                c7883i8.f32495t = c0914m;
                                c7883i8.f32496u = episodesResult5;
                                c7883i8.f32497v = episodesResult4;
                                c7883i8.f32499x = i13;
                                c7883i8.f32500y = i12;
                                InterfaceC9495S interfaceC9495S422 = interfaceC9495S;
                                c7883i8.f32501z = 6;
                                m13488e = C7893J8.m13488e(c7893j83, i20, episodesResult6, m12381w0222, c7883i8);
                                if (m13488e == enumC2975a3) {
                                }
                            }
                        }
                        c1157z2 = c1157z;
                        episodesResult = new EpisodesResult(c1157z2, null, 2, null);
                        if (episodesResult.isEmpty()) {
                        }
                        z11 = z9;
                        c7893j83 = c7893j8;
                        C12263z1 c12263z1222 = C12263z1.f51811a;
                        str12 = c7893j83.f32611o;
                        if (C12263z1.m19482j(str12) == EnumC12257x1.f51790n) {
                        }
                        EpisodesResult episodesResult922 = c8183o2.f34923b;
                        if (z11) {
                        }
                        m19385E = null;
                        if (m19385E == null) {
                        }
                        if (m19385E == null) {
                        }
                        Double m12381w02222 = AbstractC7055v.m12381w0(str23);
                        c7883i8.f32486A = interfaceC9495S;
                        c7883i8.f32492q = interfaceC7641I6;
                        c7883i8.f32493r = interfaceC7641I7;
                        c7883i8.f32494s = interfaceC7641I;
                        c7883i8.f32495t = c0914m;
                        c7883i8.f32496u = episodesResult5;
                        c7883i8.f32497v = episodesResult4;
                        c7883i8.f32499x = i13;
                        c7883i8.f32500y = i12;
                        InterfaceC9495S interfaceC9495S4222 = interfaceC9495S;
                        c7883i8.f32501z = 6;
                        m13488e = C7893J8.m13488e(c7893j83, i20, episodesResult6, m12381w02222, c7883i8);
                        if (m13488e == enumC2975a3) {
                        }
                    }
                }
                return enumC2975a;
            case 1:
                interfaceC7631D = (InterfaceC7631D) c7883i8.f32486A;
                AbstractC4759u.m7881Y(obj);
                str = "Watch auto start id=";
                str2 = "Watch miruro episodes still pending after 8000ms id=";
                C2880c2 c2880c222 = C2880c2.f10210a;
                String str242 = (String) C2880c2.f10297o2.getValue();
                c7893j83.f32609n = str242;
                m13540l = AbstractC7913L8.m13540l(str242, str22);
                C12263z1 c12263z14 = C12263z1.f51811a;
                category = c7893j83.f32597h;
                m19478f = C12263z1.m19478f(AbstractC12248u1.m19463c(category, c7893j83.f32603k == null));
                if (AbstractC5444k.m9023c(m13540l, "auto")) {
                    m13540l = m19478f;
                }
                c7893j83.f32611o = m13540l;
                C3057n0 c3057n08 = C3057n0.f11008a;
                str3 = c7893j83.f32611o;
                c3057n08.m5415e("Watch preferred server route=" + str22 + " stored=" + str242 + " selected=" + str3);
                StringBuilder sb6 = new StringBuilder("Watch episodes load start id=");
                sb6.append(i20);
                c3057n08.m5415e(sb6.toString());
                C9528m0 m15748b2 = AbstractC9502Z.m15748b(new EpisodesResult(c1157z3, null, 2, null));
                C7643J m13224e4 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C7873H8(i20, null, c7893j83), 3);
                C7643J m13224e22 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C7853F8(c7893j83, i20, m15748b2, null), 3);
                C7643J m13224e32 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C7863G8(i20, null, c7893j83), 3);
                str4 = c7893j83.f32611o;
                m9023c = AbstractC5444k.m9023c(str4, "auto");
                if (c7893j83.f32603k == null) {
                    break;
                }
                if (m9023c) {
                }
                return enumC2975a;
            case 2:
                int i26 = c7883i8.f32499x;
                z9 = c7883i8.f32498w;
                interfaceC7641I = (InterfaceC7641I) c7883i8.f32494s;
                interfaceC7641I2 = c7883i8.f32493r;
                interfaceC7641I3 = c7883i8.f32492q;
                interfaceC9495S = (InterfaceC9495S) c7883i8.f32486A;
                AbstractC4759u.m7881Y(obj);
                str9 = "Watch auto start id=";
                str8 = "Watch miruro episodes still pending after 8000ms id=";
                str5 = "Watch native catalog ready before Miruro id=";
                c1157z = c1157z3;
                c7893j8 = c7893j83;
                str10 = "Watch fast catalog id=";
                m11628F = obj;
                str6 = "Watch miruro episodes failed id=";
                enumC2975a = enumC2975a5;
                i8 = i26;
                str7 = " providers=";
                c8183o2 = (C8183o2) m11628F;
                i9 = i8;
                m13777a = c8183o2.m13777a();
                if (m13777a != null) {
                }
                z10 = c8183o2.f34924c;
                if (!z10) {
                }
                if (m13777a != null) {
                }
                c1157z2 = c1157z;
                episodesResult = new EpisodesResult(c1157z2, null, 2, null);
                if (episodesResult.isEmpty()) {
                }
                z11 = z9;
                c7893j83 = c7893j8;
                C12263z1 c12263z12222 = C12263z1.f51811a;
                str12 = c7893j83.f32611o;
                if (C12263z1.m19482j(str12) == EnumC12257x1.f51790n) {
                }
                EpisodesResult episodesResult9222 = c8183o2.f34923b;
                if (z11) {
                }
                m19385E = null;
                if (m19385E == null) {
                }
                if (m19385E == null) {
                }
                Double m12381w022222 = AbstractC7055v.m12381w0(str23);
                c7883i8.f32486A = interfaceC9495S;
                c7883i8.f32492q = interfaceC7641I6;
                c7883i8.f32493r = interfaceC7641I7;
                c7883i8.f32494s = interfaceC7641I;
                c7883i8.f32495t = c0914m;
                c7883i8.f32496u = episodesResult5;
                c7883i8.f32497v = episodesResult4;
                c7883i8.f32499x = i13;
                c7883i8.f32500y = i12;
                InterfaceC9495S interfaceC9495S42222 = interfaceC9495S;
                c7883i8.f32501z = 6;
                m13488e = C7893J8.m13488e(c7893j83, i20, episodesResult6, m12381w022222, c7883i8);
                if (m13488e == enumC2975a3) {
                }
                break;
            case 3:
                int i27 = c7883i8.f32499x;
                z9 = c7883i8.f32498w;
                interfaceC7641I = (InterfaceC7641I) c7883i8.f32494s;
                interfaceC7641I2 = c7883i8.f32493r;
                interfaceC7641I3 = c7883i8.f32492q;
                interfaceC9495S = (InterfaceC9495S) c7883i8.f32486A;
                AbstractC4759u.m7881Y(obj);
                str9 = "Watch auto start id=";
                str8 = "Watch miruro episodes still pending after 8000ms id=";
                str5 = "Watch native catalog ready before Miruro id=";
                c1157z = c1157z3;
                c7893j8 = c7893j83;
                str10 = "Watch fast catalog id=";
                m11629G = obj;
                str6 = "Watch miruro episodes failed id=";
                enumC2975a = enumC2975a5;
                i14 = i27;
                str7 = " providers=";
                c8183o2 = (C8183o2) m11629G;
                i9 = i14;
                m13777a = c8183o2.m13777a();
                if (m13777a != null) {
                }
                z10 = c8183o2.f34924c;
                if (!z10) {
                }
                if (m13777a != null) {
                }
                c1157z2 = c1157z;
                episodesResult = new EpisodesResult(c1157z2, null, 2, null);
                if (episodesResult.isEmpty()) {
                }
                z11 = z9;
                c7893j83 = c7893j8;
                C12263z1 c12263z122222 = C12263z1.f51811a;
                str12 = c7893j83.f32611o;
                if (C12263z1.m19482j(str12) == EnumC12257x1.f51790n) {
                }
                EpisodesResult episodesResult92222 = c8183o2.f34923b;
                if (z11) {
                }
                m19385E = null;
                if (m19385E == null) {
                }
                if (m19385E == null) {
                }
                Double m12381w0222222 = AbstractC7055v.m12381w0(str23);
                c7883i8.f32486A = interfaceC9495S;
                c7883i8.f32492q = interfaceC7641I6;
                c7883i8.f32493r = interfaceC7641I7;
                c7883i8.f32494s = interfaceC7641I;
                c7883i8.f32495t = c0914m;
                c7883i8.f32496u = episodesResult5;
                c7883i8.f32497v = episodesResult4;
                c7883i8.f32499x = i13;
                c7883i8.f32500y = i12;
                InterfaceC9495S interfaceC9495S422222 = interfaceC9495S;
                c7883i8.f32501z = 6;
                m13488e = C7893J8.m13488e(c7893j83, i20, episodesResult6, m12381w0222222, c7883i8);
                if (m13488e == enumC2975a3) {
                }
                break;
            case 4:
                i10 = c7883i8.f32500y;
                i11 = c7883i8.f32499x;
                EpisodesResult episodesResult13 = c7883i8.f32497v;
                EpisodesResult episodesResult14 = c7883i8.f32496u;
                m13777a = (C0914m) c7883i8.f32495t;
                interfaceC7641I4 = (InterfaceC7641I) c7883i8.f32494s;
                interfaceC7641I5 = c7883i8.f32493r;
                interfaceC7641I6 = c7883i8.f32492q;
                interfaceC9495S2 = (InterfaceC9495S) c7883i8.f32486A;
                AbstractC4759u.m7881Y(obj);
                m19385E = episodesResult13;
                str13 = " providers=";
                enumC2975a3 = enumC2975a5;
                episodesResult = episodesResult14;
                mo13253A = obj;
                c7893j82 = c7893j83;
                str10 = "Watch fast catalog id=";
                episodesResult3 = (EpisodesResult) mo13253A;
                if (episodesResult3.isEmpty()) {
                }
                break;
            case 5:
                i10 = c7883i8.f32500y;
                int i28 = c7883i8.f32499x;
                EpisodesResult episodesResult15 = c7883i8.f32497v;
                EpisodesResult episodesResult16 = c7883i8.f32496u;
                m13777a = (C0914m) c7883i8.f32495t;
                interfaceC7641I4 = (InterfaceC7641I) c7883i8.f32494s;
                interfaceC7641I5 = c7883i8.f32493r;
                interfaceC7641I6 = c7883i8.f32492q;
                interfaceC9495S2 = (InterfaceC9495S) c7883i8.f32486A;
                AbstractC4759u.m7881Y(obj);
                m19385E = episodesResult15;
                str13 = " providers=";
                enumC2975a3 = enumC2975a5;
                episodesResult = episodesResult16;
                i15 = i28;
                m13230k = obj;
                c7893j83.f32606l0 = true;
                episodesResult5 = episodesResult;
                interfaceC7641I7 = interfaceC7641I5;
                interfaceC7641I = interfaceC7641I4;
                c0914m = m13777a;
                episodesResult4 = m19385E;
                i12 = i10;
                interfaceC9495S = interfaceC9495S2;
                episodesResult6 = (EpisodesResult) m13230k;
                i13 = i15;
                Double m12381w02222222 = AbstractC7055v.m12381w0(str23);
                c7883i8.f32486A = interfaceC9495S;
                c7883i8.f32492q = interfaceC7641I6;
                c7883i8.f32493r = interfaceC7641I7;
                c7883i8.f32494s = interfaceC7641I;
                c7883i8.f32495t = c0914m;
                c7883i8.f32496u = episodesResult5;
                c7883i8.f32497v = episodesResult4;
                c7883i8.f32499x = i13;
                c7883i8.f32500y = i12;
                InterfaceC9495S interfaceC9495S4222222 = interfaceC9495S;
                c7883i8.f32501z = 6;
                m13488e = C7893J8.m13488e(c7893j83, i20, episodesResult6, m12381w02222222, c7883i8);
                if (m13488e == enumC2975a3) {
                }
                break;
            case 6:
                int i29 = c7883i8.f32500y;
                i13 = c7883i8.f32499x;
                EpisodesResult episodesResult17 = c7883i8.f32497v;
                EpisodesResult episodesResult18 = c7883i8.f32496u;
                C0914m c0914m2 = (C0914m) c7883i8.f32495t;
                InterfaceC7641I interfaceC7641I13 = (InterfaceC7641I) c7883i8.f32494s;
                InterfaceC7641I interfaceC7641I14 = c7883i8.f32493r;
                InterfaceC7641I interfaceC7641I15 = c7883i8.f32492q;
                InterfaceC9495S interfaceC9495S7 = (InterfaceC9495S) c7883i8.f32486A;
                AbstractC4759u.m7881Y(obj);
                episodesResult4 = episodesResult17;
                str13 = " providers=";
                enumC2975a3 = enumC2975a5;
                interfaceC7641I7 = interfaceC7641I14;
                interfaceC7641I = interfaceC7641I13;
                c0914m = c0914m2;
                interfaceC7641I8 = interfaceC7641I15;
                interfaceC9495S3 = interfaceC9495S7;
                episodesResult5 = episodesResult18;
                i12 = i29;
                m13488e = obj;
                episodesResult7 = (EpisodesResult) m13488e;
                int i252 = i13;
                EnumC2975a enumC2975a62 = enumC2975a3;
                InterfaceC7641I interfaceC7641I122 = interfaceC7641I8;
                C3057n0.f11008a.m5415e("Watch episodes load success id=" + i20 + str13 + AbstractC1147p.m2306R0(episodesResult7.getProviders(), null, null, null, 0, null, new C8077d6(10), 31));
                c7893j83.f32610n0 = episodesResult7;
                category4 = c7893j83.f32597h;
                if (category4 == Category.SUB) {
                    Double m12381w042 = AbstractC7055v.m12381w0(str23);
                    providers3 = episodesResult7.getProviders();
                    if (providers3 instanceof Collection) {
                        break;
                    }
                    it3 = providers3.iterator();
                    while (it3.hasNext()) {
                    }
                }
                i16 = i12;
                category5 = c7893j83.f32597h;
                if (category5 == Category.DUB) {
                }
                str15 = str23;
                c7883i8.f32486A = interfaceC9495S3;
                c7883i8.f32492q = interfaceC7641I7;
                c7883i8.f32493r = interfaceC7641I;
                c7883i8.f32494s = c0914m;
                c7883i8.f32495t = episodesResult5;
                c7883i8.f32496u = episodesResult4;
                c7883i8.f32497v = episodesResult7;
                c7883i8.f32499x = i16;
                c7883i8.f32501z = 7;
                mo13253A2 = interfaceC7641I122.mo13253A(c7883i8);
                enumC2975a4 = enumC2975a62;
                if (mo13253A2 == enumC2975a4) {
                }
                break;
            case 7:
                i17 = c7883i8.f32499x;
                EpisodesResult episodesResult19 = c7883i8.f32497v;
                EpisodesResult episodesResult20 = c7883i8.f32496u;
                EpisodesResult episodesResult21 = (EpisodesResult) c7883i8.f32495t;
                C0914m c0914m3 = (C0914m) c7883i8.f32494s;
                InterfaceC7641I interfaceC7641I16 = c7883i8.f32493r;
                InterfaceC7641I interfaceC7641I17 = c7883i8.f32492q;
                interfaceC9495S3 = (InterfaceC9495S) c7883i8.f32486A;
                AbstractC4759u.m7881Y(obj);
                episodesResult5 = episodesResult21;
                interfaceC7641I9 = interfaceC7641I17;
                enumC2975a4 = enumC2975a5;
                str15 = str23;
                interfaceC7641I = interfaceC7641I16;
                c0914m = c0914m3;
                episodesResult4 = episodesResult20;
                episodesResult8 = episodesResult19;
                mo13253A2 = obj;
                InterfaceC9495S interfaceC9495S62 = interfaceC9495S3;
                media = (Media) mo13253A2;
                if (media != null) {
                }
                str16 = c7893j83.f32611o;
                category6 = c7893j83.f32597h;
                m13539k = AbstractC7913L8.m13539k(str16, category6, episodesResult8, AbstractC7055v.m12381w0(str15));
                str17 = c7893j83.f32611o;
                if (AbstractC5444k.m9023c(m13539k, str17)) {
                }
                m13518T = c7893j83.m13518T(episodesResult8, AbstractC7055v.m12381w0(str15));
                c7893j83.f32613p = m13518T;
                C3057n0 c3057n072 = C3057n0.f11008a;
                list = c7893j83.f32613p;
                int size2 = list.size();
                str18 = c7893j83.f32611o;
                category7 = c7893j83.f32597h;
                String api22 = category7.getApi();
                sourceVariant = c7893j83.f32599i;
                String route2 = sourceVariant.getRoute();
                list2 = c7893j83.f32613p;
                episodeItem = (EpisodeItem) AbstractC1147p.m2301M0(list2);
                str19 = "none";
                if (episodeItem != null) {
                    break;
                }
                String str262 = "none";
                list3 = c7893j83.f32613p;
                episodeItem2 = (EpisodeItem) AbstractC1147p.m2308T0(list3);
                if (episodeItem2 != null) {
                    str19 = displayNumber;
                    break;
                }
                String str272 = str15;
                StringBuilder sb52 = new StringBuilder();
                EpisodesResult episodesResult122 = episodesResult4;
                sb52.append("Watch spine picked size=");
                sb52.append(size2);
                sb52.append(" preferred=");
                sb52.append(str18);
                sb52.append(" category=");
                sb52.append(api22);
                sb52.append(" variant=");
                sb52.append(route2);
                sb52.append(" first=");
                sb52.append(str262);
                sb52.append(" last=");
                sb52.append(str19);
                c3057n072.m5415e(sb52.toString());
                list4 = c7893j83.f32613p;
                if (!list4.isEmpty()) {
                }
                break;
            case 8:
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
