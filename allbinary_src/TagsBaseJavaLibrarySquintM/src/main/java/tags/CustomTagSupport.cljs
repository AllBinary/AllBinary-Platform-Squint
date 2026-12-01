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
;; package tags

(ns CustomTagSupport (:require-macros [JR]))

(JR/register 'CustomTagSupport 'javax.servlet.jsp.tagext.TagSupport '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :tagStrings nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :tagStrings (JR/scall 'TagStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (JR/jsuper-init this 'javax.servlet.jsp.tagext.TagSupport [])
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CustomTagSupport)] (jinit_0 o) o))



