package p247c4;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p047F3.C1078q;
import p047F3.C1079r;
import p065H3.C1434a;
import p065H3.C1435b;
import p065H3.C1437d;
import p065H3.C1438e;
import p090K3.C1985b;
import p153R7.AbstractC4002a;
import p166T3.C4508i;
import p169T7.AbstractC4587d;
import p213Y6.AbstractC5779a;
import p442z0.AbstractC12295c;

/* renamed from: c4.h */
/* loaded from: classes.dex */
public final class C6499h {

    /* renamed from: a */
    public final WorkDatabase_Impl f26232a;

    public /* synthetic */ C6499h(WorkDatabase_Impl workDatabase_Impl) {
        this.f26232a = workDatabase_Impl;
    }

    /* renamed from: c */
    public static void m11346c(C1985b c1985b) {
        c1985b.m4143l("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c1985b.m4143l("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        c1985b.m4143l("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        c1985b.m4143l("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        c1985b.m4143l("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        c1985b.m4143l("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        c1985b.m4143l("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c1985b.m4143l("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        c1985b.m4143l("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c1985b.m4143l("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c1985b.m4143l("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        c1985b.m4143l("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c1985b.m4143l("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        c1985b.m4143l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        c1985b.m4143l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
    }

    /* renamed from: d */
    public static C1078q m11347d(C1985b c1985b) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("work_spec_id", new C1434a(1, 1, "work_spec_id", "TEXT", null, true));
        hashMap.put("prerequisite_id", new C1434a(2, 1, "prerequisite_id", "TEXT", null, true));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new C1435b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new C1435b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new C1437d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new C1437d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        C1438e c1438e = new C1438e("Dependency", hashMap, hashSet, hashSet2);
        C1438e m3136a = C1438e.m3136a(c1985b, "Dependency");
        if (!c1438e.equals(m3136a)) {
            return new C1078q(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + c1438e + "\n Found:\n" + m3136a);
        }
        HashMap hashMap2 = new HashMap(32);
        hashMap2.put("id", new C1434a(1, 1, "id", "TEXT", null, true));
        hashMap2.put("state", new C1434a(0, 1, "state", "INTEGER", null, true));
        hashMap2.put("worker_class_name", new C1434a(0, 1, "worker_class_name", "TEXT", null, true));
        hashMap2.put("input_merger_class_name", new C1434a(0, 1, "input_merger_class_name", "TEXT", null, true));
        hashMap2.put("input", new C1434a(0, 1, "input", "BLOB", null, true));
        hashMap2.put("output", new C1434a(0, 1, "output", "BLOB", null, true));
        hashMap2.put("initial_delay", new C1434a(0, 1, "initial_delay", "INTEGER", null, true));
        hashMap2.put("interval_duration", new C1434a(0, 1, "interval_duration", "INTEGER", null, true));
        hashMap2.put("flex_duration", new C1434a(0, 1, "flex_duration", "INTEGER", null, true));
        hashMap2.put("run_attempt_count", new C1434a(0, 1, "run_attempt_count", "INTEGER", null, true));
        hashMap2.put("backoff_policy", new C1434a(0, 1, "backoff_policy", "INTEGER", null, true));
        hashMap2.put("backoff_delay_duration", new C1434a(0, 1, "backoff_delay_duration", "INTEGER", null, true));
        hashMap2.put("last_enqueue_time", new C1434a(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
        hashMap2.put("minimum_retention_duration", new C1434a(0, 1, "minimum_retention_duration", "INTEGER", null, true));
        hashMap2.put("schedule_requested_at", new C1434a(0, 1, "schedule_requested_at", "INTEGER", null, true));
        hashMap2.put("run_in_foreground", new C1434a(0, 1, "run_in_foreground", "INTEGER", null, true));
        hashMap2.put("out_of_quota_policy", new C1434a(0, 1, "out_of_quota_policy", "INTEGER", null, true));
        hashMap2.put("period_count", new C1434a(0, 1, "period_count", "INTEGER", "0", true));
        hashMap2.put("generation", new C1434a(0, 1, "generation", "INTEGER", "0", true));
        hashMap2.put("next_schedule_time_override", new C1434a(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
        hashMap2.put("next_schedule_time_override_generation", new C1434a(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
        hashMap2.put("stop_reason", new C1434a(0, 1, "stop_reason", "INTEGER", "-256", true));
        hashMap2.put("trace_tag", new C1434a(0, 1, "trace_tag", "TEXT", null, false));
        hashMap2.put("required_network_type", new C1434a(0, 1, "required_network_type", "INTEGER", null, true));
        hashMap2.put("required_network_request", new C1434a(0, 1, "required_network_request", "BLOB", "x''", true));
        hashMap2.put("requires_charging", new C1434a(0, 1, "requires_charging", "INTEGER", null, true));
        hashMap2.put("requires_device_idle", new C1434a(0, 1, "requires_device_idle", "INTEGER", null, true));
        hashMap2.put("requires_battery_not_low", new C1434a(0, 1, "requires_battery_not_low", "INTEGER", null, true));
        hashMap2.put("requires_storage_not_low", new C1434a(0, 1, "requires_storage_not_low", "INTEGER", null, true));
        hashMap2.put("trigger_content_update_delay", new C1434a(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
        hashMap2.put("trigger_max_content_delay", new C1434a(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
        hashMap2.put("content_uri_triggers", new C1434a(0, 1, "content_uri_triggers", "BLOB", null, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new C1437d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new C1437d("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        C1438e c1438e2 = new C1438e("WorkSpec", hashMap2, hashSet3, hashSet4);
        C1438e m3136a2 = C1438e.m3136a(c1985b, "WorkSpec");
        if (!c1438e2.equals(m3136a2)) {
            return new C1078q(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + c1438e2 + "\n Found:\n" + m3136a2);
        }
        HashMap hashMap3 = new HashMap(2);
        hashMap3.put("tag", new C1434a(1, 1, "tag", "TEXT", null, true));
        hashMap3.put("work_spec_id", new C1434a(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new C1435b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new C1437d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        C1438e c1438e3 = new C1438e("WorkTag", hashMap3, hashSet5, hashSet6);
        C1438e m3136a3 = C1438e.m3136a(c1985b, "WorkTag");
        if (!c1438e3.equals(m3136a3)) {
            return new C1078q(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + c1438e3 + "\n Found:\n" + m3136a3);
        }
        HashMap hashMap4 = new HashMap(3);
        hashMap4.put("work_spec_id", new C1434a(1, 1, "work_spec_id", "TEXT", null, true));
        hashMap4.put("generation", new C1434a(2, 1, "generation", "INTEGER", "0", true));
        hashMap4.put("system_id", new C1434a(0, 1, "system_id", "INTEGER", null, true));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new C1435b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        C1438e c1438e4 = new C1438e("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
        C1438e m3136a4 = C1438e.m3136a(c1985b, "SystemIdInfo");
        if (!c1438e4.equals(m3136a4)) {
            return new C1078q(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + c1438e4 + "\n Found:\n" + m3136a4);
        }
        HashMap hashMap5 = new HashMap(2);
        hashMap5.put("name", new C1434a(1, 1, "name", "TEXT", null, true));
        hashMap5.put("work_spec_id", new C1434a(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new C1435b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new C1437d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        C1438e c1438e5 = new C1438e("WorkName", hashMap5, hashSet8, hashSet9);
        C1438e m3136a5 = C1438e.m3136a(c1985b, "WorkName");
        if (!c1438e5.equals(m3136a5)) {
            return new C1078q(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + c1438e5 + "\n Found:\n" + m3136a5);
        }
        HashMap hashMap6 = new HashMap(2);
        hashMap6.put("work_spec_id", new C1434a(1, 1, "work_spec_id", "TEXT", null, true));
        hashMap6.put("progress", new C1434a(0, 1, "progress", "BLOB", null, true));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new C1435b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        C1438e c1438e6 = new C1438e("WorkProgress", hashMap6, hashSet10, new HashSet(0));
        C1438e m3136a6 = C1438e.m3136a(c1985b, "WorkProgress");
        if (!c1438e6.equals(m3136a6)) {
            return new C1078q(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + c1438e6 + "\n Found:\n" + m3136a6);
        }
        HashMap hashMap7 = new HashMap(2);
        hashMap7.put("key", new C1434a(1, 1, "key", "TEXT", null, true));
        hashMap7.put("long_value", new C1434a(0, 1, "long_value", "INTEGER", null, false));
        C1438e c1438e7 = new C1438e("Preference", hashMap7, new HashSet(0), new HashSet(0));
        C1438e m3136a7 = C1438e.m3136a(c1985b, "Preference");
        if (c1438e7.equals(m3136a7)) {
            return new C1078q(true, (String) null);
        }
        return new C1078q(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + c1438e7 + "\n Found:\n" + m3136a7);
    }

    /* renamed from: a */
    public void m11348a(HashMap hashMap) {
        Set keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            AbstractC4002a.m7151B(hashMap, new C6497f(this, 1));
            return;
        }
        StringBuilder m7628F = AbstractC4587d.m7628F();
        m7628F.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        AbstractC4587d.m7641c(size, m7628F);
        m7628F.append(")");
        C1079r m2161c = C1079r.m2161c(size, m7628F.toString());
        Iterator it = keySet.iterator();
        int i8 = 1;
        while (it.hasNext()) {
            m2161c.mo2166h(i8, (String) it.next());
            i8++;
        }
        Cursor m19516K = AbstractC12295c.m19516K(this.f26232a, m2161c, false);
        try {
            int m9603w = AbstractC5779a.m9603w(m19516K, "work_spec_id");
            if (m9603w == -1) {
                return;
            }
            while (m19516K.moveToNext()) {
                ArrayList arrayList = (ArrayList) hashMap.get(m19516K.getString(m9603w));
                if (arrayList != null) {
                    arrayList.add(C4508i.m7559a(m19516K.getBlob(0)));
                }
            }
        } finally {
            m19516K.close();
        }
    }

    /* renamed from: b */
    public void m11349b(HashMap hashMap) {
        Set keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            AbstractC4002a.m7151B(hashMap, new C6497f(this, 0));
            return;
        }
        StringBuilder m7628F = AbstractC4587d.m7628F();
        m7628F.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        AbstractC4587d.m7641c(size, m7628F);
        m7628F.append(")");
        C1079r m2161c = C1079r.m2161c(size, m7628F.toString());
        Iterator it = keySet.iterator();
        int i8 = 1;
        while (it.hasNext()) {
            m2161c.mo2166h(i8, (String) it.next());
            i8++;
        }
        Cursor m19516K = AbstractC12295c.m19516K(this.f26232a, m2161c, false);
        try {
            int m9603w = AbstractC5779a.m9603w(m19516K, "work_spec_id");
            if (m9603w == -1) {
                return;
            }
            while (m19516K.moveToNext()) {
                ArrayList arrayList = (ArrayList) hashMap.get(m19516K.getString(m9603w));
                if (arrayList != null) {
                    arrayList.add(m19516K.getString(0));
                }
            }
        } finally {
            m19516K.close();
        }
    }
}
