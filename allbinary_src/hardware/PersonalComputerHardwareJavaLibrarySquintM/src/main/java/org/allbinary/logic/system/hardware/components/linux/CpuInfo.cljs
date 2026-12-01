;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.system.hardware.components.linux

(ns CpuInfo (:require-macros [JR]))

(JR/register 'CpuInfo nil '[])

(def jsv_PROCESSOR (atom nil))
(def jsv_VENDORID (atom nil))
(def jsv_CPUFAMILY (atom nil))
(def jsv_MODEL (atom nil))
(def jsv_MODELNAME (atom nil))
(def jsv_STEPPING (atom nil))
(def jsv_CPUMHZ (atom nil))
(def jsv_CACHESIZE (atom nil))
(def jsv_FDIVBUG (atom nil))
(def jsv_HLTBUG (atom nil))
(def jsv_F00FBUG (atom nil))
(def jsv_COMABUG (atom nil))
(def jsv_FPU (atom nil))
(def jsv_FPUEXCEPTION (atom nil))
(def jsv_CPUIDLEVEL (atom nil))
(def jsv_WP (atom nil))
(def jsv_FLAGS (atom nil))
(def jsv_BOGOMIPS (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_PROCESSOR [] (JR/ensure-init jclinit-state jclinit) @jsv_PROCESSOR)
(defn jstatic_set_PROCESSOR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROCESSOR v))
(defn jstatic_VENDORID [] (JR/ensure-init jclinit-state jclinit) @jsv_VENDORID)
(defn jstatic_set_VENDORID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VENDORID v))
(defn jstatic_CPUFAMILY [] (JR/ensure-init jclinit-state jclinit) @jsv_CPUFAMILY)
(defn jstatic_set_CPUFAMILY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CPUFAMILY v))
(defn jstatic_MODEL [] (JR/ensure-init jclinit-state jclinit) @jsv_MODEL)
(defn jstatic_set_MODEL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MODEL v))
(defn jstatic_MODELNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_MODELNAME)
(defn jstatic_set_MODELNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MODELNAME v))
(defn jstatic_STEPPING [] (JR/ensure-init jclinit-state jclinit) @jsv_STEPPING)
(defn jstatic_set_STEPPING [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STEPPING v))
(defn jstatic_CPUMHZ [] (JR/ensure-init jclinit-state jclinit) @jsv_CPUMHZ)
(defn jstatic_set_CPUMHZ [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CPUMHZ v))
(defn jstatic_CACHESIZE [] (JR/ensure-init jclinit-state jclinit) @jsv_CACHESIZE)
(defn jstatic_set_CACHESIZE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CACHESIZE v))
(defn jstatic_FDIVBUG [] (JR/ensure-init jclinit-state jclinit) @jsv_FDIVBUG)
(defn jstatic_set_FDIVBUG [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FDIVBUG v))
(defn jstatic_HLTBUG [] (JR/ensure-init jclinit-state jclinit) @jsv_HLTBUG)
(defn jstatic_set_HLTBUG [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_HLTBUG v))
(defn jstatic_F00FBUG [] (JR/ensure-init jclinit-state jclinit) @jsv_F00FBUG)
(defn jstatic_set_F00FBUG [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_F00FBUG v))
(defn jstatic_COMABUG [] (JR/ensure-init jclinit-state jclinit) @jsv_COMABUG)
(defn jstatic_set_COMABUG [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_COMABUG v))
(defn jstatic_FPU [] (JR/ensure-init jclinit-state jclinit) @jsv_FPU)
(defn jstatic_set_FPU [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FPU v))
(defn jstatic_FPUEXCEPTION [] (JR/ensure-init jclinit-state jclinit) @jsv_FPUEXCEPTION)
(defn jstatic_set_FPUEXCEPTION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FPUEXCEPTION v))
(defn jstatic_CPUIDLEVEL [] (JR/ensure-init jclinit-state jclinit) @jsv_CPUIDLEVEL)
(defn jstatic_set_CPUIDLEVEL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CPUIDLEVEL v))
(defn jstatic_WP [] (JR/ensure-init jclinit-state jclinit) @jsv_WP)
(defn jstatic_set_WP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_WP v))
(defn jstatic_FLAGS [] (JR/ensure-init jclinit-state jclinit) @jsv_FLAGS)
(defn jstatic_set_FLAGS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FLAGS v))
(defn jstatic_BOGOMIPS [] (JR/ensure-init jclinit-state jclinit) @jsv_BOGOMIPS)
(defn jstatic_set_BOGOMIPS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_BOGOMIPS v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_PROCESSOR (CpuInfo/jnew_1 "processor"))
    (reset! jsv_VENDORID (CpuInfo/jnew_1 "vendor_id"))
    (reset! jsv_CPUFAMILY (CpuInfo/jnew_1 "cpu family"))
    (reset! jsv_MODEL (CpuInfo/jnew_1 "model"))
    (reset! jsv_MODELNAME (CpuInfo/jnew_1 "model name"))
    (reset! jsv_STEPPING (CpuInfo/jnew_1 "stepping"))
    (reset! jsv_CPUMHZ (CpuInfo/jnew_1 "cpu MHz"))
    (reset! jsv_CACHESIZE (CpuInfo/jnew_1 "cache size"))
    (reset! jsv_FDIVBUG (CpuInfo/jnew_1 "fdiv_bug"))
    (reset! jsv_HLTBUG (CpuInfo/jnew_1 "hlt_bug"))
    (reset! jsv_F00FBUG (CpuInfo/jnew_1 "f00f_bug"))
    (reset! jsv_COMABUG (CpuInfo/jnew_1 "coma_bug"))
    (reset! jsv_FPU (CpuInfo/jnew_1 "fpu"))
    (reset! jsv_FPUEXCEPTION (CpuInfo/jnew_1 "fpu_exception"))
    (reset! jsv_CPUIDLEVEL (CpuInfo/jnew_1 "cache size"))
    (reset! jsv_WP (CpuInfo/jnew_1 "yes"))
    (reset! jsv_FLAGS (CpuInfo/jnew_1 "flags"))
    (reset! jsv_BOGOMIPS (CpuInfo/jnew_1 "bogomips"))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  this)

    
(defn jinit_1 [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/fset this :name @l_name))
  this)

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'CpuInfo)] (jinit_1 o p_name) o))

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :name)))



