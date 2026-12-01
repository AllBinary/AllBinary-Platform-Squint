;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.logic.io.file

(ns FileUtil2 (:require-macros [JR]))

(JR/register 'FileUtil2 nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FileUtil2/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :streamUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :streamUtil (JR/scall 'StreamUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FileUtil2/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FileUtil2)] (jinit_0 o) o))

    
(defn jm_loadFileAsList_3 [this p_file p_max p_byteArray1]
  (let [ l_file (volatile! p_file) l_max (volatile! p_max) l_byteArray1 (volatile! p_byteArray1) l_inputStream (volatile! nil) l_e (volatile! nil)]
        (vreset! l_inputStream nil)
        (try (do
            (vreset! l_inputStream (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 @l_file)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :ADD) @l_e)) :else (throw jt)))))
        (JR/invoke (JR/scall 'SimpleFileUtil :jm_getInstance_0) :jm_loadFileAsList_3 @l_inputStream @l_max @l_byteArray1)))
(JR/signature 'FileUtil2 :jm_loadFileAsList_3 "Lorg/allbinary/logic/io/file/AbFile;I[B" 'jm_loadFileAsList_3)



