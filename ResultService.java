package com.offlineexam.service;
import com.offlineexam.model.Result;
import com.offlineexam.util.DataStore;
import java.util.*;
public class ResultService {
    private static final String FILE = "results.dat";
    private static List<Result> results = DataStore.load(FILE);
    private static int idSeq = 1;
    static { for(Result r: results) if(r.getId()>=idSeq) idSeq = r.getId()+1; }
    public static boolean addResult(Result r){ r = new Result(idSeq++, r.getStudentId(), r.getExamId(), r.getScore()); results.add(r); DataStore.save(FILE, results); return true; }
    public static List<Result> listByStudent(int studentId){ List<Result> out = new ArrayList<>(); for(Result r: results) if(r.getStudentId()==studentId) out.add(r); return out; }
    public static List<Result> listAll(){ return new ArrayList<>(results); }
}
