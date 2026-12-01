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

(ns SmallDelete (:require-macros [JR]))

(JR/register 'SmallDelete nil '[])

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
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_fileName]
  (let [ l_fileName (volatile! p_fileName)]
    nil (jinitfields this)
        (JR/fset this :fileName @l_fileName)
        (JR/fset this :string (JR/invoke (JR/scall 'AbFileSystem :jm_getInstance_0) :jm_readAsString_1 @l_fileName)))
  this)

(defn jnew_1 [p_fileName ]
  (let [o (JR/alloc 'SmallDelete)] (jinit_1 o p_fileName) o))

    
(defn jm_deleteAtStart_2 [this p_start p_end]
  (let [ l_start (volatile! p_start) l_end (volatile! p_end) l_beginIndex (volatile! nil) l_endIndex (volatile! nil) l_text (volatile! nil) l_idFile (volatile! nil) l_idOutData (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_beginIndex 0)
            (vreset! l_endIndex 0)
            (vreset! l_beginIndex (JR/invoke (JR/fget this :string) :jm_indexOf_1 @l_start))
            (vreset! l_endIndex (JR/invoke (JR/fget this :string) :jm_indexOf_1 @l_end))
            (if (and (and (and (and (> @l_endIndex @l_beginIndex) (>= @l_beginIndex 0)) (>= @l_endIndex 0)) (< @l_beginIndex 10)) (< @l_endIndex 525))
                (do
                (vreset! l_text (JR/invoke (JR/fget this :string) :jm_substring_2 @l_endIndex (JR/slength (JR/fget this :string))))
                (vreset! l_idFile (JR/jvm-new java.io.FileOutputStream (JR/fget this :fileName)))
                (vreset! l_idOutData (JR/jvm-new java.io.DataOutputStream @l_idFile))
                (JR/invoke @l_idOutData :jm_writeBytes_1 @l_text)
                (JR/jreturn true)))
            (JR/jreturn false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :IDLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "deleteAtStart" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'SmallDelete :jm_deleteAtStart_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_deleteAtStart_2)

    
(defn jm_deleteBetween_3 [this p_start p_end p_newText]
  (let [ l_start (volatile! p_start) l_end (volatile! p_end) l_newText (volatile! p_newText) l_beginIndex (volatile! nil) l_endIndex (volatile! nil) l_newStart (volatile! nil) l_text (volatile! nil) l_idFile (volatile! nil) l_idOutData (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_beginIndex 0)
            (vreset! l_endIndex 0)
            (vreset! l_beginIndex (JR/invoke (JR/fget this :string) :jm_indexOf_1 @l_start))
            (vreset! l_endIndex (JR/invoke (JR/fget this :string) :jm_indexOf_1 @l_end))
            (if (and (and (and (and (> @l_endIndex @l_beginIndex) (>= @l_beginIndex 0)) (>= @l_endIndex 0)) (< @l_beginIndex 50)) (< @l_endIndex 425))
                (do
                (vreset! l_newStart (JR/invoke (JR/fget this :string) :jm_substring_2 0 @l_beginIndex))
                (vreset! l_text (JR/invoke (JR/fget this :string) :jm_substring_2 (int (JR/unchecked-add @l_endIndex (JR/slength @l_end))) (JR/slength (JR/fget this :string))))
                (vreset! l_idFile (JR/jvm-new java.io.FileOutputStream (JR/fget this :fileName)))
                (vreset! l_idOutData (JR/jvm-new java.io.DataOutputStream @l_idFile))
                (JR/invoke @l_idOutData :jm_writeBytes_1 (str (JR/s (str (JR/s @l_newStart) (JR/s @l_newText))) (JR/s @l_text)))
                (JR/jreturn true)))
            (JR/jreturn false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :IDLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "deleteAtStart" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'SmallDelete :jm_deleteBetween_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_deleteBetween_3)



