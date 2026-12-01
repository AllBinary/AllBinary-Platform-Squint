;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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

(ns FileUnamedUtil (:require-macros [JR]))

(JR/register 'FileUnamedUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FileUnamedUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonSeps nil)
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'FileUnamedUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FileUnamedUtil/jstatic_instance)))

    
(defn jm_process_1 [this p_string]
  (let [ l_string (volatile! p_string) l_simplifiedString (volatile! nil)]
        (vreset! l_simplifiedString (JR/invoke @l_string :jm_toLowerCase_0))
        (vreset! l_simplifiedString (JR/invoke @l_simplifiedString :jm_replace_2 (JR/fget (JR/fget this :commonSeps) :SPACE) (JR/fget (JR/fget this :commonSeps) :UNDERSCORE)))
        (vreset! l_simplifiedString (JR/invoke @l_simplifiedString :jm_replace_2 (JR/fget (JR/fget this :commonSeps) :DASH) (JR/fget (JR/fget this :commonSeps) :UNDERSCORE)))
        @l_simplifiedString))
(JR/signature 'FileUnamedUtil :jm_process_1 "Ljava/lang/String;" 'jm_process_1)



