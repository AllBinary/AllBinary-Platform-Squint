;; Generated Code Do Not Modify

(ns AppTest (:require-macros [JR]))

(JR/register 'AppTest nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AppTest)] (jinit_0 o) o))

    
(defn jm_testAddition_0 [this]
  (let []
        (JR/scall 'Assertions :jm_assertEquals_2 2 (int (JR/unchecked-add 1 1)))))

    
(defn jm_testStringEquality_0 [this]
  (let [ l_expected (volatile! nil) l_actual (volatile! nil)]
        (vreset! l_expected "Hello World!")
        (vreset! l_actual "Hello World!")
        (JR/scall 'Assertions :jm_assertEquals_2 @l_expected @l_actual)))

    
(defn jm_testBooleanAssertions_0 [this]
  (let []
        (JR/scall 'Assertions :jm_assertTrue_1 true)
        (JR/scall 'Assertions :jm_assertFalse_1 false)))



