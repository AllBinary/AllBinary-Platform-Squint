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
;; package org.allbinary.logic.communication.log

(ns LogData (:require-macros [JR]))

(JR/register 'LogData nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :MAX 0)
  (JR/fdefault this :extension nil)
  (JR/fdefault this :backupFileExt nil)
  (JR/fdefault this :ALLBINARY nil)
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :DESCRIPTION nil)
    (JR/fset this :MAX 5000000)
    (JR/fset this :extension "log")
    (JR/fset this :backupFileExt (str (JR/s (str (JR/s (str (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP)) (JR/s "bak"))) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP)))) (JR/s "txt")))
    (JR/fset this :ALLBINARY "allbinary")
    (JR/fset this :NAME "LOG_NAME")
    (JR/fset this :DESCRIPTION "LOG_DESCRIPTION")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'LogData)] (jinit_0 o) o))



