package p247c4;

import androidx.work.impl.WorkDatabase;
import p041E6.C0907f;
import p047F3.AbstractC1081t;
import p090K3.C1992i;
import p129P.AbstractC3488b;
import p166T3.C4503d;
import p166T3.C4508i;
import p188W.AbstractC5147m;
import p407v.AbstractC11375i;

/* renamed from: c4.b */
/* loaded from: classes.dex */
public final class C6493b extends AbstractC1081t {

    /* renamed from: d */
    public final /* synthetic */ int f26219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6493b(WorkDatabase workDatabase, int i8) {
        super(workDatabase);
        this.f26219d = i8;
    }

    @Override // p047F3.AbstractC1081t
    /* renamed from: c */
    public final String mo2172c() {
        switch (this.f26219d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    /* renamed from: e */
    public final void m11311e(C1992i c1992i, Object obj) {
        int i8;
        int i9 = 1;
        switch (this.f26219d) {
            case 0:
                C6492a c6492a = (C6492a) obj;
                c1992i.mo2166h(1, c6492a.m11310b());
                c1992i.mo2166h(2, c6492a.m11309a());
                return;
            case 1:
                C6495d c6495d = (C6495d) obj;
                c1992i.mo2166h(1, c6495d.f26222a);
                c1992i.mo2162C(2, c6495d.f26223b.longValue());
                return;
            case 2:
                c1992i.mo2166h(1, ((C6500i) obj).f26233a);
                c1992i.mo2162C(2, r8.f26234b);
                c1992i.mo2162C(3, r8.f26235c);
                return;
            case 3:
                C6504m c6504m = (C6504m) obj;
                c1992i.mo2166h(1, c6504m.f26243a);
                c1992i.mo2166h(2, c6504m.f26244b);
                return;
            case 4:
                C6506o c6506o = (C6506o) obj;
                c1992i.mo2166h(1, c6506o.m11367b());
                C4508i m11366a = c6506o.m11366a();
                C4508i c4508i = C4508i.f17452b;
                c1992i.mo2163I(2, AbstractC3488b.m6395f0(m11366a));
                return;
            case 5:
                C6510s c6510s = (C6510s) obj;
                c1992i.mo2166h(1, c6510s.f26274a);
                c1992i.mo2162C(2, AbstractC3488b.m6393e0(c6510s.f26275b));
                c1992i.mo2166h(3, c6510s.f26276c);
                c1992i.mo2166h(4, c6510s.f26277d);
                C4508i c4508i2 = c6510s.f26278e;
                C4508i c4508i3 = C4508i.f17452b;
                c1992i.mo2163I(5, AbstractC3488b.m6395f0(c4508i2));
                c1992i.mo2163I(6, AbstractC3488b.m6395f0(c6510s.f26279f));
                c1992i.mo2162C(7, c6510s.f26280g);
                c1992i.mo2162C(8, c6510s.f26281h);
                c1992i.mo2162C(9, c6510s.f26282i);
                c1992i.mo2162C(10, c6510s.f26284k);
                int i10 = c6510s.f26285l;
                AbstractC5147m.m8455z(i10, "backoffPolicy");
                int m18602c = AbstractC11375i.m18602c(i10);
                if (m18602c == 0) {
                    i8 = 0;
                } else {
                    if (m18602c != 1) {
                        throw new C0907f();
                    }
                    i8 = 1;
                }
                c1992i.mo2162C(11, i8);
                c1992i.mo2162C(12, c6510s.f26286m);
                c1992i.mo2162C(13, c6510s.f26287n);
                c1992i.mo2162C(14, c6510s.f26288o);
                c1992i.mo2162C(15, c6510s.f26289p);
                c1992i.mo2162C(16, c6510s.f26290q ? 1L : 0L);
                int i11 = c6510s.f26291r;
                AbstractC5147m.m8455z(i11, "policy");
                int m18602c2 = AbstractC11375i.m18602c(i11);
                if (m18602c2 == 0) {
                    i9 = 0;
                } else if (m18602c2 != 1) {
                    throw new C0907f();
                }
                c1992i.mo2162C(17, i9);
                c1992i.mo2162C(18, c6510s.f26292s);
                c1992i.mo2162C(19, c6510s.f26293t);
                c1992i.mo2162C(20, c6510s.f26294u);
                c1992i.mo2162C(21, c6510s.f26295v);
                c1992i.mo2162C(22, c6510s.f26296w);
                String str = c6510s.f26297x;
                if (str == null) {
                    c1992i.mo2169n(23);
                } else {
                    c1992i.mo2166h(23, str);
                }
                C4503d c4503d = c6510s.f26283j;
                c1992i.mo2162C(24, AbstractC3488b.m6379T(c4503d.f17436a));
                c1992i.mo2163I(25, AbstractC3488b.m6363D(c4503d.f17437b));
                c1992i.mo2162C(26, c4503d.f17438c ? 1L : 0L);
                c1992i.mo2162C(27, c4503d.f17439d ? 1L : 0L);
                c1992i.mo2162C(28, c4503d.f17440e ? 1L : 0L);
                c1992i.mo2162C(29, c4503d.f17441f ? 1L : 0L);
                c1992i.mo2162C(30, c4503d.f17442g);
                c1992i.mo2162C(31, c4503d.f17443h);
                c1992i.mo2163I(32, AbstractC3488b.m6391d0(c4503d.f17444i));
                return;
            default:
                C6517z c6517z = (C6517z) obj;
                c1992i.mo2166h(1, c6517z.f26323a);
                c1992i.mo2166h(2, c6517z.f26324b);
                return;
        }
    }

    /* renamed from: f */
    public final void m11312f(Object obj) {
        C1992i m2170a = m2170a();
        try {
            m11311e(m2170a, obj);
            m2170a.f7195n.executeInsert();
        } finally {
            m2173d(m2170a);
        }
    }
}
