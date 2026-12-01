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
;; package org.allbinary.input.automation

(ns AbstractInputRobot (:require-macros [JR]))

(JR/register 'AbstractInputRobot nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :helpSet nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_helpSet]
  (let [ l_helpSet (volatile! p_helpSet)]
    nil (jinitfields this)
        (JR/invoke this :jm_setHelpSet_1 @l_helpSet))
  this)

(defn jnew_1 [p_helpSet ]
  (let [o (JR/alloc 'AbstractInputRobot)] (jinit_1 o p_helpSet) o))

    
(defn jm_getHelpSet_0 [this]
  (let []
        (JR/fget this :helpSet)))

    
(defn jm_mouseMove_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        (JR/invoke this :jm_mouseMove_2 (JR/fget @l_point :x) (JR/fget @l_point :y))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Moved Mouse To: x: ") (JR/s (JR/fget @l_point :x)))) (JR/s " y: "))) (JR/s (JR/fget @l_point :y))) this "moveMouse")))
(JR/signature 'AbstractInputRobot :jm_mouseMove_1 "Ljava/awt/Point;" 'jm_mouseMove_1)

    
(defn jm_mouseMoveToTarget_3 [this p_rectangle p_x p_y]
  (let [ l_rectangle (volatile! p_rectangle) l_x (volatile! p_x) l_y (volatile! p_y) l_point (volatile! nil)]
        (vreset! l_point (JR/scall 'PointHelper :jm_getCenterPoint_1 @l_rectangle))
        (JR/invoke this :jm_mouseMove_2 (JR/add (JR/fget @l_point :x) @l_x) (JR/add (JR/fget @l_point :y) @l_y))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Moved Mouse To: x: ") (JR/s (JR/fget @l_point :x)))) (JR/s " y: "))) (JR/s (JR/fget @l_point :y)))) (JR/s " in the middle of: "))) (JR/s @l_rectangle)) this "moveMouseToTarget")))
(JR/signature 'AbstractInputRobot :jm_mouseMoveToTarget_3 "Ljava/awt/Rectangle;Ljava/lang/Integer;Ljava/lang/Integer;" 'jm_mouseMoveToTarget_3)

    
(defn jm_mouseMoveToTarget_1 [this p_rectangle]
  (let [ l_rectangle (volatile! p_rectangle)]
        (JR/invoke this :jm_mouseMoveToTarget_3 @l_rectangle 0 0)))
(JR/signature 'AbstractInputRobot :jm_mouseMoveToTarget_1 "Ljava/awt/Rectangle;" 'jm_mouseMoveToTarget_1)

    
(defn jm_mouseMove_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'AbstractInputRobot :jm_mouseMove_2 "Ljava/lang/Integer;Ljava/lang/Integer;" 'jm_mouseMove_2)

    
(defn jm_setHelpSet_1 [this p_helpSet]
  (let [ l_helpSet (volatile! p_helpSet)]
        (JR/fset this :helpSet @l_helpSet)))
(JR/signature 'AbstractInputRobot :jm_setHelpSet_1 "Ljavax/help/HelpSet;" 'jm_setHelpSet_1)



