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
;; package views.generic.inventory

(ns InventorySearchLoopInfo (:require-macros [JR]))

(JR/register 'InventorySearchLoopInfo nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lastPage 0)
  (JR/fdefault this :currentPage 0)
  (JR/fdefault this :numberOfResultsOnCurrentPage 0)
  (JR/fdefault this :numberOfResults 0)
  (JR/fdefault this :CURRENT nil)
  (JR/fdefault this :NUM nil)
  (JR/fdefault this :LAST nil)
    (JR/fset this :lastPage (int (JR/unchecked-negate (JR/c2i 1))))
    (JR/fset this :currentPage (int (JR/unchecked-negate (JR/c2i 1))))
    (JR/fset this :numberOfResultsOnCurrentPage 0)
    (JR/fset this :numberOfResults 0)
    (JR/fset this :CURRENT "current: ")
    (JR/fset this :NUM " num: ")
    (JR/fset this :LAST " last: ")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InventorySearchLoopInfo)] (jinit_0 o) o))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :CURRENT))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget this :currentPage))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :NUM))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget this :numberOfResults))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :LAST))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget this :lastPage))
        (JR/to-string-of @l_stringBuffer)))



