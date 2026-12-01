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
;; package org.allbinary.business.entry

(ns EntryData (:require-macros [JR]))

(JR/register 'EntryData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (EntryData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ID nil)
  (JR/fdefault this :ENCRYPTION nil)
  (JR/fdefault this :TIMECREATED nil)
  (JR/fdefault this :LASTMODIFIED nil)
  (JR/fdefault this :DEFAULT nil)
  (JR/fdefault this :SPECIAL nil)
  (JR/fdefault this :ENABLE nil)
  (JR/fdefault this :YES nil)
  (JR/fdefault this :NO nil)
    (JR/fset this :ID "ENTRY_ID")
    (JR/fset this :ENCRYPTION "ENTRY_ENCRYPTION")
    (JR/fset this :TIMECREATED "ENTRY_TIMECREATED")
    (JR/fset this :LASTMODIFIED "ENTRY_LASTMODIFIED")
    (JR/fset this :DEFAULT "ENTRY_DEFAULT")
    (JR/fset this :SPECIAL "ENTRY_SPECIAL")
    (JR/fset this :ENABLE "ENTRY_ENABLE")
    (JR/fset this :YES "Yes")
    (JR/fset this :NO "No")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (EntryData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'EntryData)] (jinit_0 o) o))



