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
;; package org.allbinary.logic.io

(ns LineReader (:require-macros [JR]))

(JR/register 'LineReader nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :fileName nil)
  (JR/fdefault this :string nil)
  (JR/fdefault this :index 0)
  (JR/fdefault this :idFile nil)
  (JR/fdefault this :idData nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :index 0)
  this)

    
(defn jinit_1 [this p_fileName]
  (let [ l_fileName (volatile! p_fileName) l_bytes (volatile! nil) l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (vreset! l_bytes (JR/anew "BYTE" 1 100000))
            (JR/fset this :fileName @l_fileName)
            (JR/fset this :idFile (AbFileInputStream/jnew_1 @l_fileName))
            (JR/invoke (JR/fget this :idFile) :jm_read_1 @l_bytes)
            (JR/fset this :string (JR/new-string @l_bytes)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "File: ") (JR/s @l_fileName)) this "LineReader" @l_e)
            (do
                nil)) :else (throw jt))))))
  this)

(defn jnew_1 [p_fileName ]
  (let [o (JR/alloc 'LineReader)] (jinit_1 o p_fileName) o))

    
(defn jm_hasNext_0 [this]
  (let [ l_nextIndex (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_nextIndex (JR/invoke (JR/fget this :string) :jm_indexOf_2 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE) (JR/fget this :index)))
            (if (== @l_nextIndex (int (JR/unchecked-negate (JR/c2i 1))))
                (do
                (JR/jreturn false)))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "hasNext" @l_e)
            (do
                nil)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_next_0 [this]
  (let [ l_nextIndex (volatile! nil) l_temp (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_nextIndex (JR/invoke (JR/fget this :string) :jm_indexOf_2 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE) (JR/fget this :index)))
            (if (== @l_nextIndex (int (JR/unchecked-negate (JR/c2i 1))))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "next() should have been called first"))))
            (vreset! l_temp (JR/invoke (JR/fget this :string) :jm_substring_2 (JR/fget this :index) @l_nextIndex))
            (JR/fset this :index (int (JR/unchecked-add @l_nextIndex 1)))
            (JR/jreturn @l_temp))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "next" @l_e)
            (do
                nil)
            (JR/jthrow @l_e)) :else (throw jt))))))))



