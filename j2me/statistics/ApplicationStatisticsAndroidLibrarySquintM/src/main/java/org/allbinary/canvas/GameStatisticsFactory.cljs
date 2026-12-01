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
;; package org.allbinary.canvas

;;ActualPlatform
(ns GameStatisticsFactory (:require-macros [JR]))

(JR/register 'GameStatisticsFactory 'AndroidGameStatistics '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (GameStatisticsFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :stringBuffer nil)
    (JR/fset this :stringBuffer (StringMaker/jnew_0))
  this)

(defn jinit_0 [this]
  (AndroidGameStatistics/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'GameStatisticsFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GameStatisticsFactory/jstatic_SINGLETON)))

    
(defn jm_add_1 [this p_string]
  (let [ l_string (volatile! p_string)]
        (if (> (JR/invoke (JR/fget this :stringBuffer) :jm_length_0) 12000)
            (do
            (JR/invoke (JR/fget this :stringBuffer) :jm_delete_2 0 (JR/invoke (JR/fget this :stringBuffer) :jm_length_0))
            (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "Old Stats Cleared")))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 @l_string)))
(JR/signature 'GameStatisticsFactory :jm_add_1 "Ljava/lang/String;" 'jm_add_1)

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke-super 'AndroidGameStatistics this :jm_toString_0)) :jm_append_1 (JR/to-string-of (JR/fget this :stringBuffer))))))



