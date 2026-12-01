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
;; package org.allbinary.media.image.analysis

(ns ColorAverage (:require-macros [JR]))

(JR/register 'ColorAverage nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :avgRed 0.0)
  (JR/fdefault this :avgGreen 0.0)
  (JR/fdefault this :avgBlue 0.0)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke this :jm_setAvgRed_1 0)
        (JR/invoke this :jm_setAvgGreen_1 0)
        (JR/invoke this :jm_setAvgBlue_1 0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ColorAverage)] (jinit_0 o) o))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "getAvgRed(): ")
        (JR/invoke @l_stringBuffer :jm_appendfloat_1 (JR/invoke this :jm_getAvgRed_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "getAvgRed(): ")
        (JR/invoke @l_stringBuffer :jm_appendfloat_1 (JR/invoke this :jm_getAvgRed_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 "getAvgGreen(): ")
        (JR/invoke @l_stringBuffer :jm_appendfloat_1 (JR/invoke this :jm_getAvgGreen_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_getAvgRed_0 [this]
  (let []
        (JR/fget this :avgRed)))

    
(defn jm_setAvgRed_1 [this p_avgRed]
  (let [ l_avgRed (volatile! p_avgRed)]
        (JR/fset this :avgRed @l_avgRed)))
(JR/signature 'ColorAverage :jm_setAvgRed_1 "F" 'jm_setAvgRed_1)

    
(defn jm_getAvgGreen_0 [this]
  (let []
        (JR/fget this :avgGreen)))

    
(defn jm_setAvgGreen_1 [this p_avgGreen]
  (let [ l_avgGreen (volatile! p_avgGreen)]
        (JR/fset this :avgGreen @l_avgGreen)))
(JR/signature 'ColorAverage :jm_setAvgGreen_1 "F" 'jm_setAvgGreen_1)

    
(defn jm_getAvgBlue_0 [this]
  (let []
        (JR/fget this :avgBlue)))

    
(defn jm_setAvgBlue_1 [this p_avgBlue]
  (let [ l_avgBlue (volatile! p_avgBlue)]
        (JR/fset this :avgBlue @l_avgBlue)))
(JR/signature 'ColorAverage :jm_setAvgBlue_1 "F" 'jm_setAvgBlue_1)



